package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementTargetTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RemeasurementTargetTitleLengthRule rule = new RemeasurementTargetTitleLengthRule(120);
        RemeasurementTarget item = RemeasurementTargets.newRemeasurementTarget("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
