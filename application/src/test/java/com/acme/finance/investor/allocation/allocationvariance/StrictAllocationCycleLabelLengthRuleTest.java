package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAllocationCycleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StrictAllocationCycleLabelLengthRule rule = new StrictAllocationCycleLabelLengthRule(86400);
        StrictAllocationCycle item = StrictAllocationCycles.newStrictAllocationCycle("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
