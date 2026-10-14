package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFilingVarianceStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        RollingFilingVarianceStartsAtRangeRule rule = new RollingFilingVarianceStartsAtRangeRule(255, 255);
        RollingFilingVariance item = RollingFilingVariances.newRollingFilingVariance("x", "y");
        item.setStartsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
