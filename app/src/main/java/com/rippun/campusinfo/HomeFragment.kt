package com.rippun.campusinfo

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.rippun.campusinfo.databinding.FragmentHomeBinding

class HomeFragment : Fragment(R.layout.fragment_home) {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        // Setup Adapter untuk RecyclerView
        val adapter = AnnouncementAdapter { announcement ->
            // Navigasi menggunakan Safe Args
            val action = HomeFragmentDirections.actionHomeToDetail(announcement.id)
            findNavController().navigate(action)
        }

        binding.rvAnnouncements.layoutManager = LinearLayoutManager(requireContext())
        binding.rvAnnouncements.adapter = adapter

        // Ambil data dari ViewModel
        viewModel.announcements.observe(viewLifecycleOwner) { data ->
            adapter.submitList(data)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null // Poin 2.4: Mencegah Memory Leak
    }
}