package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingProvisionPreferenceRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RollingProvisionPreferenceRequiredTitleRule rule = new RollingProvisionPreferenceRequiredTitleRule("rolling provision preference needs an entry");
        RollingProvisionPreference item = RollingProvisionPreferences.newRollingProvisionPreference("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
