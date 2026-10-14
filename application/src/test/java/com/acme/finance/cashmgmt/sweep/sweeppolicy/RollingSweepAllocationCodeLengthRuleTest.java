package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingSweepAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingSweepAllocationCodeLengthRule rule = new RollingSweepAllocationCodeLengthRule(86400);
        RollingSweepAllocation item = RollingSweepAllocations.newRollingSweepAllocation("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
