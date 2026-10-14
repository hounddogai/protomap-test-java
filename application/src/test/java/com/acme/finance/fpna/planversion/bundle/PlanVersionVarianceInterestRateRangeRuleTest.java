package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionVarianceInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        PlanVersionVarianceInterestRateRangeRule rule = new PlanVersionVarianceInterestRateRangeRule(2.1, 4502.5);
        PlanVersionVariance item = PlanVersionVariances.newPlanVersionVariance("x", "y");
        item.setInterestRate(4504.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
