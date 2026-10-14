package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplatePreferenceSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        TemplatePreferenceSummaryLengthRule rule = new TemplatePreferenceSummaryLengthRule(3600);
        TemplatePreference item = TemplatePreferences.newTemplatePreference("x", "y");
        item.setSummary("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
