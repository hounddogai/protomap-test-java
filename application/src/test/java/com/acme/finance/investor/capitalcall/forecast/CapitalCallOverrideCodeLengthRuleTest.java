package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CapitalCallOverrideCodeLengthRule rule = new CapitalCallOverrideCodeLengthRule(120);
        CapitalCallOverride item = CapitalCallOverrides.newCapitalCallOverride("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
