package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallOverrideTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CapitalCallOverrideTitleLengthRule rule = new CapitalCallOverrideTitleLengthRule(3600);
        CapitalCallOverride item = CapitalCallOverrides.newCapitalCallOverride("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
