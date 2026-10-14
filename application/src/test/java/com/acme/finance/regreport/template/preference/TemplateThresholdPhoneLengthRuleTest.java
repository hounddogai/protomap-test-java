package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateThresholdPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        TemplateThresholdPhoneLengthRule rule = new TemplateThresholdPhoneLengthRule(80);
        TemplateThreshold item = TemplateThresholds.newTemplateThreshold("x", "y");
        item.setPhone("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
