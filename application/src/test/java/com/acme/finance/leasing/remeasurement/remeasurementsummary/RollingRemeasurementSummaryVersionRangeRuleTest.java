package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRemeasurementSummaryVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        RollingRemeasurementSummaryVersionRangeRule rule = new RollingRemeasurementSummaryVersionRangeRule(16, 255);
        RollingRemeasurementSummary item = RollingRemeasurementSummaries.newRollingRemeasurementSummary("x", "y");
        item.setVersion(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
