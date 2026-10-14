package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackFundPreferenceOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        FallbackFundPreferenceOwnerIdLengthRule rule = new FallbackFundPreferenceOwnerIdLengthRule(64);
        FallbackFundPreference item = FallbackFundPreferences.newFallbackFundPreference("x", "y");
        item.setOwnerId("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
