package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryHeadcountPlanEstimateExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        PrimaryHeadcountPlanEstimateExpiresAtRangeRule rule = new PrimaryHeadcountPlanEstimateExpiresAtRangeRule(16, 3600);
        PrimaryHeadcountPlanEstimate item = PrimaryHeadcountPlanEstimates.newPrimaryHeadcountPlanEstimate("x", "y");
        item.setExpiresAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
