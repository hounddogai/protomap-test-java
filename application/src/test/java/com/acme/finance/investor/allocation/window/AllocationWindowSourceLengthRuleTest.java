package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationWindowSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        AllocationWindowSourceLengthRule rule = new AllocationWindowSourceLengthRule(120);
        AllocationWindow item = AllocationWindows.newAllocationWindow("x", "y");
        item.setSource("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
