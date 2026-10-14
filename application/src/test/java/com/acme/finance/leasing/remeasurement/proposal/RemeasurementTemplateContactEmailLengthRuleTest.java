package com.acme.finance.leasing.remeasurement.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementTemplateContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        RemeasurementTemplateContactEmailLengthRule rule = new RemeasurementTemplateContactEmailLengthRule(1000);
        RemeasurementTemplate item = RemeasurementTemplates.newRemeasurementTemplate("x", "y");
        item.setContactEmail("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
