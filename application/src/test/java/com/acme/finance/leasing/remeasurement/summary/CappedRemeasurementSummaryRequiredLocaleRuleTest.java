package com.acme.finance.leasing.remeasurement.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedRemeasurementSummaryRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        CappedRemeasurementSummaryRequiredLocaleRule rule = new CappedRemeasurementSummaryRequiredLocaleRule("capped remeasurement summary needs this field");
        CappedRemeasurementSummary item = CappedRemeasurementSummaries.newCappedRemeasurementSummary("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
