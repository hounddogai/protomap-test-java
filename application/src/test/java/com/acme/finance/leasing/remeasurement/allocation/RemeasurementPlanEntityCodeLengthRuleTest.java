package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementPlanEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        RemeasurementPlanEntityCodeLengthRule rule = new RemeasurementPlanEntityCodeLengthRule(32);
        RemeasurementPlan item = RemeasurementPlans.newRemeasurementPlan("x", "y");
        item.setEntityCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
