package com.novach.hppapp.adapter

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.novach.hppapp.fragments.kasir.KasirLaporanFragment
import com.novach.hppapp.fragments.kasir.KasirPenjualanFragment
import com.novach.hppapp.fragments.kasir.KasirStokFragment

class KasirPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> KasirStokFragment()
            1 -> KasirPenjualanFragment()
            2 -> KasirLaporanFragment()
            else -> throw IllegalStateException("Invalid position $position")
        }
    }
}
