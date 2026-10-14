package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainAdjustmentAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        GlobalApprovalChainAdjustmentAmountRangeRule rule = new GlobalApprovalChainAdjustmentAmountRangeRule(5.8, 4040.2);
        GlobalApprovalChainAdjustment item = GlobalApprovalChainAdjustments.newGlobalApprovalChainAdjustment("x", "y");
        item.setAmount(4041.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
