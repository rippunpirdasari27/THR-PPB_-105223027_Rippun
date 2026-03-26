package com.rippun.campusinfo

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.rippun.campusinfo.databinding.FragmentScheduleBinding


class ScheduleFragment : Fragment(R.layout.fragment_schedule) {

    private var _binding: FragmentScheduleBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}