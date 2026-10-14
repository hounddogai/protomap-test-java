package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplatePreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplatePreferenceRequiredCodeRule rule = new TemplatePreferenceRequiredCodeRule("template preference needs this field");
        TemplatePreference item = TemplatePreferences.newTemplatePreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
