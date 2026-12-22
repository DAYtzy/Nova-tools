external val window: dynamic
external val screen: dynamic
external val performance: dynamic
external val URL: dynamic

var mulaiPada = 0.0
var tersimpan = 0.0
var timer: dynamic = null

fun gambarWaktu() {
    val ms = tersimpan + if (timer != null) (performance.now() as Double) - mulaiPada else 0.0
    val d = (ms / 100).toInt()
    el("waktu").textContent = "${(d / 600).toString().padStart(2, '0')}:${(d / 10 % 60).toString().padStart(2, '0')}.${d % 10}"
}

fun infoHp() {
    val dasar = "Layar ${screen.width} x ${screen.height}, " +
        (if (navigator.onLine == true) "online" else "offline")
    el("info").textContent = dasar
    if (navigator.getBattery != undefined) navigator.getBattery().then { b: dynamic ->
        val persen = ((b.level as Double) * 100).toInt()
        el("info").textContent = "$dasar, baterai $persen%" + if (b.charging == true) " (mengisi)" else ""
    }
}

fun kompres() {
    val file = el("foto").files[0]
    if (file == null || file == undefined) return
    val img: dynamic = document.createElement("img")
    img.onerror = { el("ukuran").textContent = "Foto tidak bisa dibaca, pilih JPG atau PNG" }
    img.onload = {
        val w = img.width as Int
        val h = img.height as Int
        val skala = minOf(1.0, 1600.0 / maxOf(w, h))
        val c: dynamic = document.createElement("canvas")
        c.width = (w * skala).toInt()
        c.height = (h * skala).toInt()
        val g = c.getContext("2d")
        g.fillStyle = "#fff"
        g.fillRect(0, 0, c.width, c.height)
        g.drawImage(img, 0, 0, c.width, c.height)
        val hasil = c.toDataURL("image/jpeg", 0.7) as String
        val asal = (file.size as Number).toInt() / 1024
        val baru = (hasil.length - 23) * 3 / 4 / 1024
        el("ukuran").textContent = "$asal KB jadi $baru KB"
        el("unduh").href = hasil
        el("unduh").hidden = false
        URL.revokeObjectURL(img.src)
    }
    img.src = URL.createObjectURL(file)
}

fun siapkanHp() {
    el("mulai").onclick = {
        if (timer == null) {
            mulaiPada = performance.now() as Double
            timer = window.setInterval({ gambarWaktu() }, 100)
            el("mulai").textContent = "Jeda"
        } else {
            tersimpan += (performance.now() as Double) - mulaiPada
            window.clearInterval(timer)
            timer = null
            el("mulai").textContent = "Mulai"
        }
        gambarWaktu()
    }
    el("reset").onclick = {
        tersimpan = 0.0
        mulaiPada = performance.now() as Double
        gambarWaktu()
    }
    el("foto").onchange = { el("unduh").hidden = true; kompres() }
    val warna = listOf("#f00", "#0f0", "#00f", "#fff", "#000")
    var i = 0
    el("tes").onclick = { i = 0; el("layar").style.background = warna[0]; el("layar").hidden = false }
    el("layar").onclick = {
        i++
        if (i < warna.size) el("layar").style.background = warna[i] else el("layar").hidden = true
    }
    el("cek").onclick = { infoHp() }
    gambarWaktu(); infoHp()
}
