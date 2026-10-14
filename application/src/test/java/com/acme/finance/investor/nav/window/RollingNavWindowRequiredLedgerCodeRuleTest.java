package com.acme.finance.investor.nav.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingNavWindowRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        RollingNavWindowRequiredLedgerCodeRule rule = new RollingNavWindowRequiredLedgerCodeRule("rolling nav window needs an entry");
        RollingNavWindow item = RollingNavWindows.newRollingNavWindow("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
