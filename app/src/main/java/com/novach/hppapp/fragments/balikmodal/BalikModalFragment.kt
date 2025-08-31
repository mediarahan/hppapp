package com.novach.hppapp.fragments.balikmodal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.tabs.TabLayoutMediator
import com.novach.hppapp.adapter.BalikModalPagerAdapter
import com.novach.hppapp.databinding.FragmentBalikModalBinding

class BalikModalFragment : Fragment() {

    private var _binding: FragmentBalikModalBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBalikModalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = BalikModalPagerAdapter(this)
        binding.balikModalViewPager.adapter = adapter

        TabLayoutMediator(binding.balikModalTabLayout, binding.balikModalViewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Modal Awal"
                1 -> "Pemasukan"
                2 -> "Pengeluaran"
                else -> null
            }
        }.attach()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}