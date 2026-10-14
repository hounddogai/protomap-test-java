package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeasePreferenceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LeasePreferenceRequiredLabelRule rule = new LeasePreferenceRequiredLabelRule("lease preference needs a value");
        LeasePreference item = LeasePreferences.newLeasePreference("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
