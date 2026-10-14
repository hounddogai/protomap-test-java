package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainAdjustmentFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        ApprovalChainAdjustmentFxRateRangeRule rule = new ApprovalChainAdjustmentFxRateRangeRule(1.6, 2180.9);
        ApprovalChainAdjustment item = ApprovalChainAdjustments.newApprovalChainAdjustment("x", "y");
        item.setFxRate(2182.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
