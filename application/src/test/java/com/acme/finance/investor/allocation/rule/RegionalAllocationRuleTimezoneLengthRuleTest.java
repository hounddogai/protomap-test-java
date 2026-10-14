package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationRuleTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        RegionalAllocationRuleTimezoneLengthRule rule = new RegionalAllocationRuleTimezoneLengthRule(1000);
        RegionalAllocationRule item = RegionalAllocationRules.newRegionalAllocationRule("x", "y");
        item.setTimezone("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
