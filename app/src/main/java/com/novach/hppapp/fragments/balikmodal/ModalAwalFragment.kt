package com.novach.hppapp.fragments.balikmodal

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.novach.hppapp.R
import com.novach.hppapp.databinding.FragmentModalAwalBinding
import com.novach.hppapp.fragments.dialog.TambahModalDialogFragment

class ModalAwalFragment : Fragment() {

    private var _binding: FragmentModalAwalBinding? = null
    private val binding get() = _binding!!  // Safe accessor

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentModalAwalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.fabModalAwal.setOnClickListener {
            setupTambahModalDialog()
        }
    }

    private fun setupTambahModalDialog() {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.fragment_tambah_modal_dialog, null)

        AlertDialog.Builder(requireContext())
            .setView(dialogView)  // <-- set custom view here
            .setPositiveButton("Simpan") { dialog, _ ->

            }
            .setNegativeButton("Batal", null)
            .show()

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null // prevent memory leaks
    }
}
