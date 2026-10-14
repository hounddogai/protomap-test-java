package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementDraftPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        RemeasurementDraftPrincipalRangeRule rule = new RemeasurementDraftPrincipalRangeRule(0.5, 636.2);
        RemeasurementDraft item = RemeasurementDrafts.newRemeasurementDraft("x", "y");
        item.setPrincipal(637.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
