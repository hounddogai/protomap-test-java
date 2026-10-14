package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledVarianceThresholdRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        ScheduledVarianceThresholdRequiredEntityCodeRule rule = new ScheduledVarianceThresholdRequiredEntityCodeRule("scheduled variance threshold needs a value");
        ScheduledVarianceThreshold item = ScheduledVarianceThresholds.newScheduledVarianceThreshold("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
