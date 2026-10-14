package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralOverrideLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DeferralOverrideLabelLengthRule rule = new DeferralOverrideLabelLengthRule(120);
        DeferralOverride item = DeferralOverrides.newDeferralOverride("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
