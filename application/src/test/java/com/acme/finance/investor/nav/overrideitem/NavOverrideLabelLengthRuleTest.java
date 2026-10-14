package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavOverrideLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        NavOverrideLabelLengthRule rule = new NavOverrideLabelLengthRule(64);
        NavOverride item = NavOverrides.newNavOverride("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
