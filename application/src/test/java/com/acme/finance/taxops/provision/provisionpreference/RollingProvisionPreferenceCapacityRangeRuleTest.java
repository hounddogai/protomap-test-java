package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingProvisionPreferenceCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        RollingProvisionPreferenceCapacityRangeRule rule = new RollingProvisionPreferenceCapacityRangeRule(120, 255);
        RollingProvisionPreference item = RollingProvisionPreferences.newRollingProvisionPreference("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
