package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationWindowTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AllocationWindowTitleLengthRule rule = new AllocationWindowTitleLengthRule(80);
        AllocationWindow item = AllocationWindows.newAllocationWindow("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
