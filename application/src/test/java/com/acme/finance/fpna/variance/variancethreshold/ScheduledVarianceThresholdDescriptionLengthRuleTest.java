package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledVarianceThresholdDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        ScheduledVarianceThresholdDescriptionLengthRule rule = new ScheduledVarianceThresholdDescriptionLengthRule(120);
        ScheduledVarianceThreshold item = ScheduledVarianceThresholds.newScheduledVarianceThreshold("x", "y");
        item.setDescription("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
