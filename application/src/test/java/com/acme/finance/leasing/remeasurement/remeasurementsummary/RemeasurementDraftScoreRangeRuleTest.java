package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementDraftScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        RemeasurementDraftScoreRangeRule rule = new RemeasurementDraftScoreRangeRule(10.0, 197.1);
        RemeasurementDraft item = RemeasurementDrafts.newRemeasurementDraft("x", "y");
        item.setScore(198.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
