package com.acme.finance.spendctl.spendlimit.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitPreferenceRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        SpendLimitPreferenceRequiredOwnerIdRule rule = new SpendLimitPreferenceRequiredOwnerIdRule("spend limit preference needs a value");
        SpendLimitPreference item = SpendLimitPreferences.newSpendLimitPreference("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
