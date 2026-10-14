package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplatePreferenceRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        TemplatePreferenceRequiredSourceRule rule = new TemplatePreferenceRequiredSourceRule("template preference needs an entry");
        TemplatePreference item = TemplatePreferences.newTemplatePreference("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
