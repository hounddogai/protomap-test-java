package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainSummary item = ApprovalChainSummaries.newApprovalChainSummary("code-61", "label-444");
        ApprovalChainSummaryView view = ApprovalChainSummaryViews.toApprovalChainSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainSummaryViews.toApprovalChainSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
