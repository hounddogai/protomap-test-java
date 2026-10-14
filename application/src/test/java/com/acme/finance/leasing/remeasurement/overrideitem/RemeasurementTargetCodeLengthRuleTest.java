package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RemeasurementTargetCodeLengthRule rule = new RemeasurementTargetCodeLengthRule(64);
        RemeasurementTarget item = RemeasurementTargets.newRemeasurementTarget("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
