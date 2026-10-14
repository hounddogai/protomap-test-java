package com.acme.finance.leasing.remeasurement.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedRemeasurementSummaryLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CappedRemeasurementSummaryLabelLengthRule rule = new CappedRemeasurementSummaryLabelLengthRule(16);
        CappedRemeasurementSummary item = CappedRemeasurementSummaries.newCappedRemeasurementSummary("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
