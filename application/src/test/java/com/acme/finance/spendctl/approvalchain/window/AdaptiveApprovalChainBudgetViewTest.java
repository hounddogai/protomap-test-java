package com.acme.finance.spendctl.approvalchain.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveApprovalChainBudget item = AdaptiveApprovalChainBudgets.newAdaptiveApprovalChainBudget("code-602", "title-645");
        AdaptiveApprovalChainBudgetView view = AdaptiveApprovalChainBudgetViews.toAdaptiveApprovalChainBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveApprovalChainBudgetViews.toAdaptiveApprovalChainBudgetViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
