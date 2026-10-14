package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NavAllocationCodeLengthRule rule = new NavAllocationCodeLengthRule(16);
        NavAllocation item = NavAllocations.newNavAllocation("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
