package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackAllocationItemCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackAllocationItemCodeLengthRule rule = new FallbackAllocationItemCodeLengthRule(16);
        FallbackAllocationItem item = FallbackAllocationItems.newFallbackAllocationItem("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
