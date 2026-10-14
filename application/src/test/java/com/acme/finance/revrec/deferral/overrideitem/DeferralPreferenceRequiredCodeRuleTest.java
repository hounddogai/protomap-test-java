package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DeferralPreferenceRequiredCodeRule rule = new DeferralPreferenceRequiredCodeRule("deferral preference needs this field");
        DeferralPreference item = DeferralPreferences.newDeferralPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
