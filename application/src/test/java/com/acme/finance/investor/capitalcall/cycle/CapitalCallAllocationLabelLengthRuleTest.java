package com.acme.finance.investor.capitalcall.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallAllocationLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CapitalCallAllocationLabelLengthRule rule = new CapitalCallAllocationLabelLengthRule(255);
        CapitalCallAllocation item = CapitalCallAllocations.newCapitalCallAllocation("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
