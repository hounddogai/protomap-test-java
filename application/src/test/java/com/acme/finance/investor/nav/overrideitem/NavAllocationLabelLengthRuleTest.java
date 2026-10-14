package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavAllocationLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        NavAllocationLabelLengthRule rule = new NavAllocationLabelLengthRule(255);
        NavAllocation item = NavAllocations.newNavAllocation("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
