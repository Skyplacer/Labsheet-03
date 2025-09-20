package com.example.maddlab3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.maddlab3.databinding.FragmentInputBinding
import java.text.DecimalFormat
import kotlin.math.round

class InputFragment : Fragment() {

    private var _binding: FragmentInputBinding? = null
    private val binding get() = _binding!!

    private val formatter = DecimalFormat("#.###") // up to 3 decimals (no trailing zeros)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInputBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.btnCalculate.setOnClickListener {
            val a = binding.etA.text.toString().trim()
            val b = binding.etB.text.toString().trim()

            if (a.isEmpty() || b.isEmpty()) {
                Toast.makeText(requireContext(), "Enter both numbers", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val x = a.toDoubleOrNull()
            val y = b.toDoubleOrNull()

            if (x == null || y == null) {
                Toast.makeText(requireContext(), "Invalid number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val checkedId = binding.ops.checkedRadioButtonId
            if (checkedId == View.NO_ID) {
                Toast.makeText(requireContext(), "Select an operation", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val op = requireView().findViewById<RadioButton>(checkedId).text.toString()
            val result = when (op) {
                "+" -> x + y
                "−" -> x - y
                "×" -> x * y
                "÷" -> {
                    if (y == 0.0) {
                        Toast.makeText(requireContext(), "Cannot divide by zero", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }
                    x / y
                }
                else -> null
            } ?: return@setOnClickListener

            val formatted = formatter.format(result)

            parentFragmentManager.beginTransaction()
                .replace((requireActivity() as MainActivity).findViewById<View>(R.id.fragment_container).id,
                    ResultFragment.newInstance(formatted))
                .addToBackStack("result")
                .commit()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}