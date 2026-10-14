package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RemeasurementDraftRequiredCodeRule rule = new RemeasurementDraftRequiredCodeRule("remeasurement draft needs an entry");
        RemeasurementDraft item = RemeasurementDrafts.newRemeasurementDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
