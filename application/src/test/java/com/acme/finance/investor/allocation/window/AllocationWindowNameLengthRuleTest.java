package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AllocationWindowNameLengthRule rule = new AllocationWindowNameLengthRule(120);
        AllocationWindow item = AllocationWindows.newAllocationWindow("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
