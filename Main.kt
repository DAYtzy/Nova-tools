import kotlin.math.ceil

external val document: dynamic
external val navigator: dynamic

fun el(id: String): dynamic = document.getElementById(id)

fun rupiah(n: Double): String {
    val s = n.toLong().toString().reversed().chunked(3).joinToString(".").reversed()
    return "Rp$s"
}

// Patungan: tagihan + servis, dibagi rata, dibulatkan ke atas per Rp100
fun hitungPatungan() {
    val total = el("total").value.unsafeCast<String>().toDoubleOrNull() ?: 0.0
    val orang = el("orang").value.unsafeCast<String>().toIntOrNull() ?: 0
    val persen = el("servis").value.unsafeCast<String>().toDoubleOrNull() ?: 0.0
    el("hasil").textContent = if (total <= 0 || orang < 1 || persen < 0) "Isi total dan jumlah orang"
    else rupiah(ceil(total * (1 + persen / 100) / orang / 100) * 100) + " per orang"
}

fun hitungKata() {
    val teks = el("teks").value.unsafeCast<String>()
    val kata = teks.split(Regex("\\s+")).count { it.isNotBlank() }
    el("jumlah").textContent = "$kata kata, ${teks.length} karakter"
}

fun buatSandi() {
    val huruf = "abcdefghijkmnpqrstuvwxyzABCDEFGHJKLMNPQRSTUVWXYZ23456789!@#%&*"
    val panjang = (el("panjang").value.unsafeCast<String>().toIntOrNull() ?: 16).coerceIn(8, 64)
    el("panjang").value = "$panjang"
    val acak: dynamic = js("crypto.getRandomValues(new Uint32Array(64))")
    el("sandi").textContent = (0 until panjang).map { i ->
        val n = (acak[i] as Double).toLong() and 0xffffffffL
        huruf[(n % huruf.length).toInt()]
    }.joinToString("")
}

fun main() {
    listOf("total", "orang", "servis").forEach { el(it).oninput = { hitungPatungan() } }
    el("teks").oninput = { hitungKata() }
    el("buat").onclick = { buatSandi(); el("salin").textContent = "Salin" }
    el("salin").onclick = {
        navigator.clipboard.writeText(el("sandi").textContent)
            .then { el("salin").textContent = "Tersalin" }
            .catch { el("salin").textContent = "Gagal, salin manual" }
    }
    hitungPatungan(); hitungKata(); buatSandi(); siapkanHp()
}
