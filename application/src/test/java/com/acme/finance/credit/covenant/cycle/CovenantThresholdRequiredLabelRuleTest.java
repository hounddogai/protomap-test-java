package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantThresholdRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CovenantThresholdRequiredLabelRule rule = new CovenantThresholdRequiredLabelRule("covenant threshold needs this field");
        CovenantThreshold item = CovenantThresholds.newCovenantThreshold("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
