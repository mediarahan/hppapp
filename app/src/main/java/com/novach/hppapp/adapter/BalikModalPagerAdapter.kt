package com.novach.hppapp.adapter

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.novach.hppapp.fragments.balikmodal.ModalAwalFragment
import com.novach.hppapp.fragments.balikmodal.PemasukanFragment
import com.novach.hppapp.fragments.balikmodal.PengeluaranFragment

class BalikModalPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> ModalAwalFragment()
            1 -> PemasukanFragment()
            2 -> PengeluaranFragment()
            else -> throw IllegalStateException("Invalid position $position")
        }
    }
}
