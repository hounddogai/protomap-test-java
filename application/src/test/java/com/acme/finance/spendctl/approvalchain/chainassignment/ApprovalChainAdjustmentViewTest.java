package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainAdjustment item = ApprovalChainAdjustments.newApprovalChainAdjustment("code-147", "title-707");
        ApprovalChainAdjustmentView view = ApprovalChainAdjustmentViews.toApprovalChainAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainAdjustmentViews.toApprovalChainAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
