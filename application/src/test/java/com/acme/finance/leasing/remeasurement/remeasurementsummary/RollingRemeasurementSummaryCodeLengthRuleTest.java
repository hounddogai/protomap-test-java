package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRemeasurementSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingRemeasurementSummaryCodeLengthRule rule = new RollingRemeasurementSummaryCodeLengthRule(3600);
        RollingRemeasurementSummary item = RollingRemeasurementSummaries.newRollingRemeasurementSummary("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
