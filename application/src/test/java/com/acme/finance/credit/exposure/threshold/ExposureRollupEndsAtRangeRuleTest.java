package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureRollupEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        ExposureRollupEndsAtRangeRule rule = new ExposureRollupEndsAtRangeRule(80, 1000);
        ExposureRollup item = ExposureRollups.newExposureRollup("x", "y");
        item.setEndsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
