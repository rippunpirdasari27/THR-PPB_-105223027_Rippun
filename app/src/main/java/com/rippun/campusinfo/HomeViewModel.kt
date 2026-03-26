package com.rippun.campusinfo

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {
    private val _announcements = MutableLiveData<List<Announcement>>()
    val announcements: LiveData<List<Announcement>> = _announcements

    init {
        _announcements.value = listOf(
            Announcement(1, "Libur Idul Fitri 1446H", "25 Maret 2026", "Akademik", "Sesuai SK Rektor..."),
            Announcement(2, "Pendaftaran Beasiswa", "28 Maret 2026", "Beasiswa", "Terbuka untuk semua..."),
            Announcement(3, "Workshop Android", "05 April 2026", "Event", "Belajar Kotlin..."),
            Announcement(4, "KRS Semester Genap", "10 April 2026", "Akademik", "Segera validasi..."),
            Announcement(5, "Green Campus Expo", "15 April 2026", "Event", "Pameran inovasi...")
        )
    }
}