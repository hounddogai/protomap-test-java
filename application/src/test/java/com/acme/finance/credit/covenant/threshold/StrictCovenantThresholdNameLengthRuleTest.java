package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictCovenantThresholdNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StrictCovenantThresholdNameLengthRule rule = new StrictCovenantThresholdNameLengthRule(3600);
        StrictCovenantThreshold item = StrictCovenantThresholds.newStrictCovenantThreshold("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
