package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryHeadcountPlanEstimateCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        PrimaryHeadcountPlanEstimateCostRangeRule rule = new PrimaryHeadcountPlanEstimateCostRangeRule(5.5, 1960.2);
        PrimaryHeadcountPlanEstimate item = PrimaryHeadcountPlanEstimates.newPrimaryHeadcountPlanEstimate("x", "y");
        item.setCost(1961.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
