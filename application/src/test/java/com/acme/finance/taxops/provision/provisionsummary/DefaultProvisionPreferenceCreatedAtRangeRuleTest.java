package com.acme.finance.taxops.provision.provisionsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultProvisionPreferenceCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        DefaultProvisionPreferenceCreatedAtRangeRule rule = new DefaultProvisionPreferenceCreatedAtRangeRule(255, 3600);
        DefaultProvisionPreference item = DefaultProvisionPreferences.newDefaultProvisionPreference("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
