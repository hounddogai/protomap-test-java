package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackAllocationItemRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FallbackAllocationItemRequiredNameRule rule = new FallbackAllocationItemRequiredNameRule("fallback allocation item needs an entry");
        FallbackAllocationItem item = FallbackAllocationItems.newFallbackAllocationItem("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
