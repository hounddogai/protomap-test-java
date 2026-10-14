package com.acme.finance.investor.nav.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingNavWindowTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RollingNavWindowTitleLengthRule rule = new RollingNavWindowTitleLengthRule(255);
        RollingNavWindow item = RollingNavWindows.newRollingNavWindow("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
