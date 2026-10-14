package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralPreferenceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DeferralPreferenceLabelLengthRule rule = new DeferralPreferenceLabelLengthRule(16);
        DeferralPreference item = DeferralPreferences.newDeferralPreference("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
