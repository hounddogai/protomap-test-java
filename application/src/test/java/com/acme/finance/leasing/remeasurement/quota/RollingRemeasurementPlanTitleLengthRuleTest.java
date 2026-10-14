package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRemeasurementPlanTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RollingRemeasurementPlanTitleLengthRule rule = new RollingRemeasurementPlanTitleLengthRule(16);
        RollingRemeasurementPlan item = RollingRemeasurementPlans.newRollingRemeasurementPlan("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
