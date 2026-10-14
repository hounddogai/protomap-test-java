package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredApprovalChainEstimateRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        TieredApprovalChainEstimateRateRangeRule rule = new TieredApprovalChainEstimateRateRangeRule(8.7, 3073.7);
        TieredApprovalChainEstimate item = TieredApprovalChainEstimates.newTieredApprovalChainEstimate("x", "y");
        item.setRate(3075.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
