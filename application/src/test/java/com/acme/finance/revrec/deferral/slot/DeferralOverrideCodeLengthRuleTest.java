package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DeferralOverrideCodeLengthRule rule = new DeferralOverrideCodeLengthRule(32);
        DeferralOverride item = DeferralOverrides.newDeferralOverride("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
