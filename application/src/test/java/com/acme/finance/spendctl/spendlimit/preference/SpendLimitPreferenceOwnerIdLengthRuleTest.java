package com.acme.finance.spendctl.spendlimit.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitPreferenceOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        SpendLimitPreferenceOwnerIdLengthRule rule = new SpendLimitPreferenceOwnerIdLengthRule(3600);
        SpendLimitPreference item = SpendLimitPreferences.newSpendLimitPreference("x", "y");
        item.setOwnerId("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
