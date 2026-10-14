package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainRule item = ApprovalChainRules.newApprovalChainRule("code-287", "title-949");
        ApprovalChainRuleView view = ApprovalChainRuleViews.toApprovalChainRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainRuleViews.toApprovalChainRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
