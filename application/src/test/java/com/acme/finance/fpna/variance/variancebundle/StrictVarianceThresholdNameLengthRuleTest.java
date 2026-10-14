package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictVarianceThresholdNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StrictVarianceThresholdNameLengthRule rule = new StrictVarianceThresholdNameLengthRule(3600);
        StrictVarianceThreshold item = StrictVarianceThresholds.newStrictVarianceThreshold("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
