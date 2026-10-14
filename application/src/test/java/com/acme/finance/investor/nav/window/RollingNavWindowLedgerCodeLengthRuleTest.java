package com.acme.finance.investor.nav.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingNavWindowLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        RollingNavWindowLedgerCodeLengthRule rule = new RollingNavWindowLedgerCodeLengthRule(120);
        RollingNavWindow item = RollingNavWindows.newRollingNavWindow("x", "y");
        item.setLedgerCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
