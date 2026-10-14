package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementDraftMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        RemeasurementDraftMaximumRangeRule rule = new RemeasurementDraftMaximumRangeRule(9.4, 2502.0);
        RemeasurementDraft item = RemeasurementDrafts.newRemeasurementDraft("x", "y");
        item.setMaximum(2503.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
