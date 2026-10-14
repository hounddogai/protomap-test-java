package com.acme.finance.fpna.variance.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryVarianceThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryVarianceThresholdRequiredCodeRule rule = new PrimaryVarianceThresholdRequiredCodeRule("primary variance threshold needs a value");
        PrimaryVarianceThreshold item = PrimaryVarianceThresholds.newPrimaryVarianceThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
