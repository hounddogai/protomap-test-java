package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRemeasurementSummaryRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RollingRemeasurementSummaryRequiredLabelRule rule = new RollingRemeasurementSummaryRequiredLabelRule("rolling remeasurement summary needs this field");
        RollingRemeasurementSummary item = RollingRemeasurementSummaries.newRollingRemeasurementSummary("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
