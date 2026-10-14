package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NavOverrideCodeLengthRule rule = new NavOverrideCodeLengthRule(1000);
        NavOverride item = NavOverrides.newNavOverride("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
