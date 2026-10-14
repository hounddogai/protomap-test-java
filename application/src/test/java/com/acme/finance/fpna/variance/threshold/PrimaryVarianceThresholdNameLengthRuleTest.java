package com.acme.finance.fpna.variance.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryVarianceThresholdNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimaryVarianceThresholdNameLengthRule rule = new PrimaryVarianceThresholdNameLengthRule(1000);
        PrimaryVarianceThreshold item = PrimaryVarianceThresholds.newPrimaryVarianceThreshold("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
