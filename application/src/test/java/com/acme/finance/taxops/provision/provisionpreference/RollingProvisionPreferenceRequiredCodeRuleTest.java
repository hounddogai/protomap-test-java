package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingProvisionPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingProvisionPreferenceRequiredCodeRule rule = new RollingProvisionPreferenceRequiredCodeRule("rolling provision preference needs a value");
        RollingProvisionPreference item = RollingProvisionPreferences.newRollingProvisionPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
