package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeasePreferenceValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        LeasePreferenceValueDateRangeRule rule = new LeasePreferenceValueDateRangeRule(32, 64);
        LeasePreference item = LeasePreferences.newLeasePreference("x", "y");
        item.setValueDate(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
