package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingProvisionPreferencePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        RollingProvisionPreferencePrincipalRangeRule rule = new RollingProvisionPreferencePrincipalRangeRule(5.4, 4014.0);
        RollingProvisionPreference item = RollingProvisionPreferences.newRollingProvisionPreference("x", "y");
        item.setPrincipal(4015.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
