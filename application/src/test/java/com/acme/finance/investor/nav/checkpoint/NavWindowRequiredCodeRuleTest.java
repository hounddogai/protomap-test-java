package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        NavWindowRequiredCodeRule rule = new NavWindowRequiredCodeRule("nav window needs a value");
        NavWindow item = NavWindows.newNavWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
