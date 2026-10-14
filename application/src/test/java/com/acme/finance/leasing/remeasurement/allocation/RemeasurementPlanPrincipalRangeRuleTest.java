package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementPlanPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        RemeasurementPlanPrincipalRangeRule rule = new RemeasurementPlanPrincipalRangeRule(4.4, 1056.3);
        RemeasurementPlan item = RemeasurementPlans.newRemeasurementPlan("x", "y");
        item.setPrincipal(1057.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
