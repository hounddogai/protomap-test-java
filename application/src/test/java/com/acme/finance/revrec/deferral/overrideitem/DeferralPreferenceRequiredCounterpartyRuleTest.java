package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralPreferenceRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        DeferralPreferenceRequiredCounterpartyRule rule = new DeferralPreferenceRequiredCounterpartyRule("deferral preference needs this field");
        DeferralPreference item = DeferralPreferences.newDeferralPreference("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
