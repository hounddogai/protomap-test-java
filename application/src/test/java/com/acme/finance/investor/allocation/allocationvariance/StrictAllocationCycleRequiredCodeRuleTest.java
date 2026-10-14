package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAllocationCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictAllocationCycleRequiredCodeRule rule = new StrictAllocationCycleRequiredCodeRule("strict allocation cycle needs an entry");
        StrictAllocationCycle item = StrictAllocationCycles.newStrictAllocationCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
