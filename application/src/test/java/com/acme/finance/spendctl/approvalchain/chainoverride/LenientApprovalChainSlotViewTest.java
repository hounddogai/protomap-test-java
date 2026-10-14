package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientApprovalChainSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientApprovalChainSlot item = LenientApprovalChainSlots.newLenientApprovalChainSlot("code-529", "label-841");
        LenientApprovalChainSlotView view = LenientApprovalChainSlotViews.toLenientApprovalChainSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientApprovalChainSlotViews.toLenientApprovalChainSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
