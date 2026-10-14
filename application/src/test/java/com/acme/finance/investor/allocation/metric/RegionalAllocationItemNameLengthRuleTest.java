package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationItemNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RegionalAllocationItemNameLengthRule rule = new RegionalAllocationItemNameLengthRule(86400);
        RegionalAllocationItem item = RegionalAllocationItems.newRegionalAllocationItem("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
