package com.novach.hppapp.fragments.kasir

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.viewpager.widget.PagerAdapter
import com.google.android.material.tabs.TabLayoutMediator
import com.novach.hppapp.adapter.KasirPagerAdapter
import com.novach.hppapp.databinding.FragmentKasirBinding

class KasirFragment : Fragment() {

    private var _binding: FragmentKasirBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentKasirBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = KasirPagerAdapter(this)
        binding.kasirViewPager.adapter = adapter

        TabLayoutMediator(binding.kasirTabLayout, binding.kasirViewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Stok"
                1 -> "Penjualan"
                2 -> "Laporan"
                else -> null
            }
        }.attach()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}