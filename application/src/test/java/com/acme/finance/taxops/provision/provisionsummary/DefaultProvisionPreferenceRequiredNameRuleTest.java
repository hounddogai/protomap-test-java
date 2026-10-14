package com.acme.finance.taxops.provision.provisionsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultProvisionPreferenceRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        DefaultProvisionPreferenceRequiredNameRule rule = new DefaultProvisionPreferenceRequiredNameRule("default provision preference needs this field");
        DefaultProvisionPreference item = DefaultProvisionPreferences.newDefaultProvisionPreference("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
