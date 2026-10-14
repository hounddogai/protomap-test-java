package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallMappingTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CapitalCallMappingTitleLengthRule rule = new CapitalCallMappingTitleLengthRule(32);
        CapitalCallMapping item = CapitalCallMappings.newCapitalCallMapping("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
