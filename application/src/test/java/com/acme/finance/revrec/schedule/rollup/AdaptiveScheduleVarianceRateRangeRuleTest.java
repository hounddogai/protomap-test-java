package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveScheduleVarianceRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        AdaptiveScheduleVarianceRateRangeRule rule = new AdaptiveScheduleVarianceRateRangeRule(3.5, 3030.0);
        AdaptiveScheduleVariance item = AdaptiveScheduleVariances.newAdaptiveScheduleVariance("x", "y");
        item.setRate(3031.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
