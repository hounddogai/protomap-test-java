package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingProvisionPreferenceCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        RollingProvisionPreferenceCeilingRangeRule rule = new RollingProvisionPreferenceCeilingRangeRule(5.9, 3858.1);
        RollingProvisionPreference item = RollingProvisionPreferences.newRollingProvisionPreference("x", "y");
        item.setCeiling(3859.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
