package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseVarianceCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        PeriodCloseVarianceCapacityRangeRule rule = new PeriodCloseVarianceCapacityRangeRule(32, 80);
        PeriodCloseVariance item = PeriodCloseVariances.newPeriodCloseVariance("x", "y");
        item.setCapacity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
