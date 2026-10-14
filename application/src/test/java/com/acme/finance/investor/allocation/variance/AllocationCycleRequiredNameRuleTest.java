package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationCycleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AllocationCycleRequiredNameRule rule = new AllocationCycleRequiredNameRule("allocation cycle needs this field");
        AllocationCycle item = AllocationCycles.newAllocationCycle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
