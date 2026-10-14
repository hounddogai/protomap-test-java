package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationMappingBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        AllocationMappingBudgetRangeRule rule = new AllocationMappingBudgetRangeRule(6.8, 2989.5);
        AllocationMapping item = AllocationMappings.newAllocationMapping("x", "y");
        item.setBudget(2991.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
