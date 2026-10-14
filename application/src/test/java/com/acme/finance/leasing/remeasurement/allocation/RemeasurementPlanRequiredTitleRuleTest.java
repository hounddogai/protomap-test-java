package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementPlanRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RemeasurementPlanRequiredTitleRule rule = new RemeasurementPlanRequiredTitleRule("remeasurement plan needs a value");
        RemeasurementPlan item = RemeasurementPlans.newRemeasurementPlan("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
