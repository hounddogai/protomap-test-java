package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainVarianceExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        ApprovalChainVarianceExpiresAtRangeRule rule = new ApprovalChainVarianceExpiresAtRangeRule(255, 255);
        ApprovalChainVariance item = ApprovalChainVariances.newApprovalChainVariance("x", "y");
        item.setExpiresAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
