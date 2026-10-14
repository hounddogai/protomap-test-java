package com.acme.finance.investor.capitalcall.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallAllocationExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        CapitalCallAllocationExternalRefLengthRule rule = new CapitalCallAllocationExternalRefLengthRule(86400);
        CapitalCallAllocation item = CapitalCallAllocations.newCapitalCallAllocation("x", "y");
        item.setExternalRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
