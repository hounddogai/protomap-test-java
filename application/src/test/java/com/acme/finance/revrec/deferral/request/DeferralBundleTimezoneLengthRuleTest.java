package com.acme.finance.revrec.deferral.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralBundleTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        DeferralBundleTimezoneLengthRule rule = new DeferralBundleTimezoneLengthRule(120);
        DeferralBundle item = DeferralBundles.newDeferralBundle("x", "y");
        item.setTimezone("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
