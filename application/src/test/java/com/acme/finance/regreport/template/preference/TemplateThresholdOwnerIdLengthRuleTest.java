package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateThresholdOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        TemplateThresholdOwnerIdLengthRule rule = new TemplateThresholdOwnerIdLengthRule(32);
        TemplateThreshold item = TemplateThresholds.newTemplateThreshold("x", "y");
        item.setOwnerId("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
