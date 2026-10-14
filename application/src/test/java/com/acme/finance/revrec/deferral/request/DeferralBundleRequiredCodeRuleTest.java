package com.acme.finance.revrec.deferral.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DeferralBundleRequiredCodeRule rule = new DeferralBundleRequiredCodeRule("deferral bundle needs a value");
        DeferralBundle item = DeferralBundles.newDeferralBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
