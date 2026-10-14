package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NavAdjustmentCodeLengthRule rule = new NavAdjustmentCodeLengthRule(255);
        NavAdjustment item = NavAdjustments.newNavAdjustment("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
