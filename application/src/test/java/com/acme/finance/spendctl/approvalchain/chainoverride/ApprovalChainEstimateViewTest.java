package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainEstimate item = ApprovalChainEstimates.newApprovalChainEstimate("code-475", "title-573");
        ApprovalChainEstimateView view = ApprovalChainEstimateViews.toApprovalChainEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainEstimateViews.toApprovalChainEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
