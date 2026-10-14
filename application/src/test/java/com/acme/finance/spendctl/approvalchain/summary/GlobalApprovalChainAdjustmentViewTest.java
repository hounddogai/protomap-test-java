package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalApprovalChainAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalApprovalChainAdjustment item = GlobalApprovalChainAdjustments.newGlobalApprovalChainAdjustment("code-434", "name-791");
        GlobalApprovalChainAdjustmentView view = GlobalApprovalChainAdjustmentViews.toGlobalApprovalChainAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalApprovalChainAdjustmentViews.toGlobalApprovalChainAdjustmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
