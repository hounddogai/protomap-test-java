package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDeferralGroupCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        GlobalDeferralGroupCurrencyLengthRule rule = new GlobalDeferralGroupCurrencyLengthRule(3600);
        GlobalDeferralGroup item = GlobalDeferralGroups.newGlobalDeferralGroup("x", "y");
        item.setCurrency("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
