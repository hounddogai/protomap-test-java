package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainAdjustmentLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        GlobalApprovalChainAdjustmentLocaleLengthRule rule = new GlobalApprovalChainAdjustmentLocaleLengthRule(32);
        GlobalApprovalChainAdjustment item = GlobalApprovalChainAdjustments.newGlobalApprovalChainAdjustment("x", "y");
        item.setLocale("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
