package com.pia.post4pmob_050

data class Warga(
    val NamaLengkap: String,
    val NIK: String,
    val Kabupaten: String,
    val Kecamatan: String,
    val Desa: String,
    val RT: String,
    val RW: String,
    val JenisKelamin: String,
    val StatusPernikahan: String
) {
    override fun toString(): String {
        return """
            NIK: $NIK
            Alamat: Desa $Desa, Kecamatan $Kecamatan,$Kabupaten
            RT/RW: $RT/$RW
            Jenis Kelamin: $JenisKelamin
            Status: $StatusPernikahan
        """.trimIndent()
    }
}