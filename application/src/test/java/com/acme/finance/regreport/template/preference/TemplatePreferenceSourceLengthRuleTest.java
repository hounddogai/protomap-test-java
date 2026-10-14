package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplatePreferenceSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        TemplatePreferenceSourceLengthRule rule = new TemplatePreferenceSourceLengthRule(86400);
        TemplatePreference item = TemplatePreferences.newTemplatePreference("x", "y");
        item.setSource("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
