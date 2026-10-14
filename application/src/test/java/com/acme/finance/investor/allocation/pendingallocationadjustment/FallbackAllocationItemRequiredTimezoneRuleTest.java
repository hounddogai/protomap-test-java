package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackAllocationItemRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        FallbackAllocationItemRequiredTimezoneRule rule = new FallbackAllocationItemRequiredTimezoneRule("fallback allocation item needs a value");
        FallbackAllocationItem item = FallbackAllocationItems.newFallbackAllocationItem("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
