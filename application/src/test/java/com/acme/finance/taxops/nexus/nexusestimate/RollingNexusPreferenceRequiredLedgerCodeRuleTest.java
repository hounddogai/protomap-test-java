package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingNexusPreferenceRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        RollingNexusPreferenceRequiredLedgerCodeRule rule = new RollingNexusPreferenceRequiredLedgerCodeRule("rolling nexus preference needs a value");
        RollingNexusPreference item = RollingNexusPreferences.newRollingNexusPreference("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
