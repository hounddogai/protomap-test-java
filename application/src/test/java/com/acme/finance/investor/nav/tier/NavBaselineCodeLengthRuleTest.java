package com.acme.finance.investor.nav.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NavBaselineCodeLengthRule rule = new NavBaselineCodeLengthRule(1000);
        NavBaseline item = NavBaselines.newNavBaseline("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
