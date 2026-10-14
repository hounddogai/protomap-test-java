package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationWindowPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        AllocationWindowPrincipalRangeRule rule = new AllocationWindowPrincipalRangeRule(6.5, 121.6);
        AllocationWindow item = AllocationWindows.newAllocationWindow("x", "y");
        item.setPrincipal(123.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
