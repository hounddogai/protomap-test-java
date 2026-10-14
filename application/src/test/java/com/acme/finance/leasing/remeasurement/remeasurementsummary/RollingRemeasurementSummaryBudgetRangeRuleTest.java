package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRemeasurementSummaryBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        RollingRemeasurementSummaryBudgetRangeRule rule = new RollingRemeasurementSummaryBudgetRangeRule(1.5, 1802.0);
        RollingRemeasurementSummary item = RollingRemeasurementSummaries.newRollingRemeasurementSummary("x", "y");
        item.setBudget(1803.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
