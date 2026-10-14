package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRemeasurementPlanFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        RollingRemeasurementPlanFxRateRangeRule rule = new RollingRemeasurementPlanFxRateRangeRule(8.9, 2966.4);
        RollingRemeasurementPlan item = RollingRemeasurementPlans.newRollingRemeasurementPlan("x", "y");
        item.setFxRate(2967.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
