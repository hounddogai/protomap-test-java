package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallOverrideSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        CapitalCallOverrideSourceLengthRule rule = new CapitalCallOverrideSourceLengthRule(255);
        CapitalCallOverride item = CapitalCallOverrides.newCapitalCallOverride("x", "y");
        item.setSource("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
