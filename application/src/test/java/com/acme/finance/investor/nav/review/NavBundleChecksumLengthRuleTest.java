package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavBundleChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        NavBundleChecksumLengthRule rule = new NavBundleChecksumLengthRule(86400);
        NavBundle item = NavBundles.newNavBundle("x", "y");
        item.setChecksum("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
