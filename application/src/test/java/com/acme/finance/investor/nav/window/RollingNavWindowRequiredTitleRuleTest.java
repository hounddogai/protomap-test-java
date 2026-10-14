package com.acme.finance.investor.nav.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingNavWindowRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RollingNavWindowRequiredTitleRule rule = new RollingNavWindowRequiredTitleRule("rolling nav window needs an entry");
        RollingNavWindow item = RollingNavWindows.newRollingNavWindow("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
