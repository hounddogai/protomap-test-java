package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainAdjustmentRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        GlobalApprovalChainAdjustmentRequiredLocaleRule rule = new GlobalApprovalChainAdjustmentRequiredLocaleRule("global approval chain adjustment needs this field");
        GlobalApprovalChainAdjustment item = GlobalApprovalChainAdjustments.newGlobalApprovalChainAdjustment("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
