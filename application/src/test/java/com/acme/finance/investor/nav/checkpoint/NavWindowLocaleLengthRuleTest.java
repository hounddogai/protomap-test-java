package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavWindowLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        NavWindowLocaleLengthRule rule = new NavWindowLocaleLengthRule(255);
        NavWindow item = NavWindows.newNavWindow("x", "y");
        item.setLocale("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
