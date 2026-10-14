package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantThresholdLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CovenantThresholdLabelLengthRule rule = new CovenantThresholdLabelLengthRule(80);
        CovenantThreshold item = CovenantThresholds.newCovenantThreshold("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
