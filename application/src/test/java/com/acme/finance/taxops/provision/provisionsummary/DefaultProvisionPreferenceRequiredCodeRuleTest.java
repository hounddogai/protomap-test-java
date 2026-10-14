package com.acme.finance.taxops.provision.provisionsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultProvisionPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultProvisionPreferenceRequiredCodeRule rule = new DefaultProvisionPreferenceRequiredCodeRule("default provision preference needs a value");
        DefaultProvisionPreference item = DefaultProvisionPreferences.newDefaultProvisionPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
