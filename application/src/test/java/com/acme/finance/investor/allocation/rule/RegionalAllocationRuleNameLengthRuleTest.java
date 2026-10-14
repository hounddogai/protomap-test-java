package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationRuleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RegionalAllocationRuleNameLengthRule rule = new RegionalAllocationRuleNameLengthRule(86400);
        RegionalAllocationRule item = RegionalAllocationRules.newRegionalAllocationRule("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
