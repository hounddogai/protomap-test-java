package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavAllocationCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        NavAllocationCategoryLengthRule rule = new NavAllocationCategoryLengthRule(86400);
        NavAllocation item = NavAllocations.newNavAllocation("x", "y");
        item.setCategory("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
