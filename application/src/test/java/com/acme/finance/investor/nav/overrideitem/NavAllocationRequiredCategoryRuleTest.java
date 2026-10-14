package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavAllocationRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        NavAllocationRequiredCategoryRule rule = new NavAllocationRequiredCategoryRule("nav allocation needs this field");
        NavAllocation item = NavAllocations.newNavAllocation("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
