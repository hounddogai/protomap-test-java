package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RemeasurementRuleCodeLengthRule rule = new RemeasurementRuleCodeLengthRule(3600);
        RemeasurementRule item = RemeasurementRules.newRemeasurementRule("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
