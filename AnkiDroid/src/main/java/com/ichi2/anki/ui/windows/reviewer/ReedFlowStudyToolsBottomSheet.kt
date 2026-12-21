// SPDX-License-Identifier: GPL-3.0-or-later

package com.ichi2.anki.ui.windows.reviewer

import android.os.Bundle
import android.view.View
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.ichi2.anki.R

/** The study workspace actions exposed from the ReedFlow reviewer toolbar. */
class ReedFlowStudyToolsBottomSheet : BottomSheetDialogFragment(R.layout.fragment_reedflow_study_tools) {
    interface Listener {
        fun onReedFlowStudyToolSelected(action: Action)
    }

    enum class Action {
        EDIT,
        CARD_INFO,
        MARK,
        REPLAY,
        UNDO,
        BURY,
        SUSPEND,
        DECK_OPTIONS,
        RESET_PROGRESS,
        AUTO_ADVANCE,
    }

    private val listener: Listener?
        get() = activity as? Listener

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?,
    ) {
        super.onViewCreated(view, savedInstanceState)

        val actions = mapOf(
            R.id.reedflow_tool_edit to Action.EDIT,
            R.id.reedflow_tool_card_info to Action.CARD_INFO,
            R.id.reedflow_tool_mark to Action.MARK,
            R.id.reedflow_tool_replay to Action.REPLAY,
            R.id.reedflow_tool_undo to Action.UNDO,
            R.id.reedflow_tool_bury to Action.BURY,
            R.id.reedflow_tool_suspend to Action.SUSPEND,
            R.id.reedflow_tool_deck_options to Action.DECK_OPTIONS,
            R.id.reedflow_tool_reset to Action.RESET_PROGRESS,
            R.id.reedflow_tool_auto_advance to Action.AUTO_ADVANCE,
        )
        actions.forEach { (viewId, action) ->
            view.findViewById<View>(viewId).setOnClickListener {
                listener?.onReedFlowStudyToolSelected(action)
                dismiss()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        BottomSheetBehavior.from(requireView().parent as View).state = BottomSheetBehavior.STATE_EXPANDED
    }

    companion object {
        const val TAG = "ReedFlowStudyToolsBottomSheet"
    }
}
