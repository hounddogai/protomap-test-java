package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainVarianceFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        ApprovalChainVarianceFxRateRangeRule rule = new ApprovalChainVarianceFxRateRangeRule(4.3, 2011.4);
        ApprovalChainVariance item = ApprovalChainVariances.newApprovalChainVariance("x", "y");
        item.setFxRate(2012.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
