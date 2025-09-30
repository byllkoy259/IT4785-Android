import kotlin.math.abs

class PhanSo(var tuSo: Int = 0, var mauSo: Int = 1) {

    // Nhập phân số từ bàn phím
    fun nhapPhanSo() {
        while (true) {
            println("Nhập tử số: ")
            tuSo = readln().toInt()
            println("Nhập mẫu số: ")
            mauSo = readln().toInt()

            if (tuSo == 0 || mauSo == 0) {
                println("Tử số hoặc mẫu số không được bằng 0. Hãy nhập lại!")
            } else {
                break
            }
        }
    }

    // In phân số
    fun inPhanSo() {
        println("$tuSo/$mauSo")
    }

    // Hàm UCLN
    fun ucln(a: Int, b: Int): Int {
        var x = abs(a)
        var y = abs(b)
        while (x != y) {
            if (x > y) {
                x -= y
            } else {
                y -= x
            }
        }
        return x
    }

    // Tối giản phân số
    fun toiGianPhanSo() {
        val gcd = ucln(tuSo, mauSo)
        tuSo /= gcd
        mauSo /= gcd
    }

    // So sánh phân số
    fun soSanhPhanSo(ps: PhanSo): Int {
        val a = tuSo * ps.mauSo
        val b = ps.tuSo * mauSo
        return when {
            a < b -> -1
            a > b -> 1
            else -> 0
        }
    }

    // Tính tổng
    fun tinhTong(ps: PhanSo): PhanSo {
        val kq = PhanSo()
        kq.tuSo = tuSo * ps.mauSo + ps.tuSo * mauSo
        kq.mauSo = mauSo * ps.mauSo
        kq.toiGianPhanSo()
        return kq
    }
}

fun main() {
    println("Nhập số lượng phân số: ")
    val n = readln().toInt()
    val mangPhanSo = Array(n) { PhanSo() }

    // Nhập mảng phân số
    for (i in 0 until n) {
        println("-> Nhập phân số thứ ${i + 1}:")
        mangPhanSo[i].nhapPhanSo()
    }

    // In ra mảng phân số
    println("\n-> Mảng phân số vừa nhập")
    mangPhanSo.forEach { it.inPhanSo() }

    // Tối giản các phân số
    println("\n-> Mảng phân số sau khi tối giản")
    mangPhanSo.forEach {
        it.toiGianPhanSo()
        it.inPhanSo()
    }

    // Tính tổng các phân số
    println("\n-> Tổng các phân số")
    var tong = mangPhanSo[0]
    for (i in 1 until n) {
        tong = tong.tinhTong(mangPhanSo[i])
    }
    tong.inPhanSo()

    // Tìm phân số lớn nhất
    println("\n-> Phân số lớn nhất")
    val max = mangPhanSo.maxWithOrNull { a, b -> a.soSanhPhanSo(b) }!!
    max.inPhanSo()

    // Sắp xếp mảng theo thứ tự giảm dần
    println("\n-> Mảng phân số sắp xếp giảm dần")
    val sapXep = mangPhanSo.sortedWith { a, b -> b.soSanhPhanSo(a) }
    sapXep.forEach { it.inPhanSo() }
}