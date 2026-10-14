package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRemeasurementPlanRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingRemeasurementPlanRequiredCodeRule rule = new RollingRemeasurementPlanRequiredCodeRule("rolling remeasurement plan needs this field");
        RollingRemeasurementPlan item = RollingRemeasurementPlans.newRollingRemeasurementPlan("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
