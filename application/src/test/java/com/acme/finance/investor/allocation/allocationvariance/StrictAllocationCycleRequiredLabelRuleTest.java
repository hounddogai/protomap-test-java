package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAllocationCycleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StrictAllocationCycleRequiredLabelRule rule = new StrictAllocationCycleRequiredLabelRule("strict allocation cycle needs an entry");
        StrictAllocationCycle item = StrictAllocationCycles.newStrictAllocationCycle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
