package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavProfileLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        NavProfileLabelLengthRule rule = new NavProfileLabelLengthRule(64);
        NavProfile item = NavProfiles.newNavProfile("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
