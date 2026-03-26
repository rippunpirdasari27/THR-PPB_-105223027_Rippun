package com.rippun.campusinfo

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels // Pastikan import ini benar
import com.rippun.campusinfo.databinding.FragmentProfileBinding

class ProfileFragment : Fragment(R.layout.fragment_profile) {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    // Menggunakan activityViewModels agar bisa berbagi data dengan HomeFragment [cite: 31]
    private val userViewModel: UserViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentProfileBinding.bind(view)

        // Observasi data nama dari ViewModel [cite: 31]
        userViewModel.userName.observe(viewLifecycleOwner) { name ->
            binding.tvProfileName.text = name
        }
        binding.tvProfileName.text = "Rippun Pirdasari"
        binding.tvProfileNIM.text = "NIM: 105223027"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null // Mencegah memory leak sesuai syarat tugas [cite: 29]
    }
}