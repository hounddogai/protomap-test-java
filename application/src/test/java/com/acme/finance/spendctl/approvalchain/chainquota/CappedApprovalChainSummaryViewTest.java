package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedApprovalChainSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedApprovalChainSummary item = CappedApprovalChainSummaries.newCappedApprovalChainSummary("code-174", "title-786");
        CappedApprovalChainSummaryView view = CappedApprovalChainSummaryViews.toCappedApprovalChainSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedApprovalChainSummaryViews.toCappedApprovalChainSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
