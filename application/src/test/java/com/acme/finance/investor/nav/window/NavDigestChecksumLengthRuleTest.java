package com.acme.finance.investor.nav.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavDigestChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        NavDigestChecksumLengthRule rule = new NavDigestChecksumLengthRule(255);
        NavDigest item = NavDigests.newNavDigest("x", "y");
        item.setChecksum("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
