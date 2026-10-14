package com.acme.finance.leasing.remeasurement.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedRemeasurementSummaryLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        CappedRemeasurementSummaryLocaleLengthRule rule = new CappedRemeasurementSummaryLocaleLengthRule(64);
        CappedRemeasurementSummary item = CappedRemeasurementSummaries.newCappedRemeasurementSummary("x", "y");
        item.setLocale("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
