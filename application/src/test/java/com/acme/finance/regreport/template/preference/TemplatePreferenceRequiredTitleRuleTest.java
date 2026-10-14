package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplatePreferenceRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TemplatePreferenceRequiredTitleRule rule = new TemplatePreferenceRequiredTitleRule("template preference needs a value");
        TemplatePreference item = TemplatePreferences.newTemplatePreference("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
