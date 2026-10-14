package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainBudget item = ApprovalChainBudgets.newApprovalChainBudget("code-43", "title-270");
        ApprovalChainBudgetView view = ApprovalChainBudgetViews.toApprovalChainBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainBudgetViews.toApprovalChainBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
