package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationScoreCodeLengthRule rule = new AllocationScoreCodeLengthRule(16);
        AllocationScore item = AllocationScores.newAllocationScore("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
