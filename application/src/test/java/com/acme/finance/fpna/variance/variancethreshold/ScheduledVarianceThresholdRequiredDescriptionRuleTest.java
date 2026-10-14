package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledVarianceThresholdRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        ScheduledVarianceThresholdRequiredDescriptionRule rule = new ScheduledVarianceThresholdRequiredDescriptionRule("scheduled variance threshold needs a value");
        ScheduledVarianceThreshold item = ScheduledVarianceThresholds.newScheduledVarianceThreshold("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
