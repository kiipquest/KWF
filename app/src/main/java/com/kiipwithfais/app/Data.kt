package com.kiipwithfais.app

data class Kata(val ko: String, val roma: String, val id: String, val contoh: String, val arti: String)

val kamus = listOf(
    Kata("안녕하세요", "annyeonghaseyo", "halo", "안녕하세요, 선생님.", "Halo, Guru."),
    Kata("감사합니다", "gamsahamnida", "terima kasih", "도와주셔서 감사합니다.", "Terima kasih sudah membantu."),
    Kata("학교", "hakgyo", "sekolah", "저는 학교에 가요.", "Saya pergi ke sekolah."),
    Kata("회사", "hoesa", "perusahaan, kantor", "회사에서 일해요.", "Saya bekerja di perusahaan."),
    Kata("병원", "byeongwon", "rumah sakit", "병원이 어디예요?", "Rumah sakit di mana?"),
    Kata("가족", "gajok", "keluarga", "우리 가족은 네 명이에요.", "Keluarga kami empat orang."),
    Kata("밥", "bap", "nasi, makanan", "밥을 먹어요.", "Saya makan nasi."),
    Kata("버스", "beoseu", "bus", "버스를 타요.", "Saya naik bus.")
)

val hangul = listOf(
    "ㅏ" to "a", "ㅑ" to "ya", "ㅓ" to "eo", "ㅕ" to "yeo", "ㅗ" to "o", "ㅛ" to "yo",
    "ㅜ" to "u", "ㅠ" to "yu", "ㅡ" to "eu", "ㅣ" to "i",
    "ㄱ" to "g/k", "ㄴ" to "n", "ㄷ" to "d/t", "ㄹ" to "r/l", "ㅁ" to "m", "ㅂ" to "b/p",
    "ㅅ" to "s", "ㅇ" to "-/ng", "ㅈ" to "j", "ㅊ" to "ch", "ㅋ" to "k", "ㅌ" to "t",
    "ㅍ" to "p", "ㅎ" to "h"
)

val modul = listOf("Kosakata", "Tata bahasa", "Percakapan", "Materi KIIP level 0–5",
    "Keterampilan bahasa", "AI Tutor", "Video AI", "Latihan dan ujian",
    "Progres belajar", "Profil dan pengaturan")
