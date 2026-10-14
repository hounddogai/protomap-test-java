package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationWindowRequiredCodeRule rule = new AllocationWindowRequiredCodeRule("allocation window needs this field");
        AllocationWindow item = AllocationWindows.newAllocationWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
