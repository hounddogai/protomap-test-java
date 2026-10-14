package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledVarianceThresholdEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        ScheduledVarianceThresholdEntityCodeLengthRule rule = new ScheduledVarianceThresholdEntityCodeLengthRule(120);
        ScheduledVarianceThreshold item = ScheduledVarianceThresholds.newScheduledVarianceThreshold("x", "y");
        item.setEntityCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
