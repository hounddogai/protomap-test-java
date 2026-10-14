package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationRulePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        RegionalAllocationRulePhoneLengthRule rule = new RegionalAllocationRulePhoneLengthRule(80);
        RegionalAllocationRule item = RegionalAllocationRules.newRegionalAllocationRule("x", "y");
        item.setPhone("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
