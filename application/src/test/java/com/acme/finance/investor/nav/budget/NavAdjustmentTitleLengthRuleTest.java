package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavAdjustmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        NavAdjustmentTitleLengthRule rule = new NavAdjustmentTitleLengthRule(120);
        NavAdjustment item = NavAdjustments.newNavAdjustment("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
