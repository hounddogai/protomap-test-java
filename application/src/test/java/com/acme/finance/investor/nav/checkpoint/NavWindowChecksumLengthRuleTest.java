package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavWindowChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        NavWindowChecksumLengthRule rule = new NavWindowChecksumLengthRule(32);
        NavWindow item = NavWindows.newNavWindow("x", "y");
        item.setChecksum("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
