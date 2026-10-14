package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationItemSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        RegionalAllocationItemSourceLengthRule rule = new RegionalAllocationItemSourceLengthRule(120);
        RegionalAllocationItem item = RegionalAllocationItems.newRegionalAllocationItem("x", "y");
        item.setSource("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
