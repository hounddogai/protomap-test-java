package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationScoreRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationScoreRequiredCodeRule rule = new AllocationScoreRequiredCodeRule("allocation score needs this field");
        AllocationScore item = AllocationScores.newAllocationScore("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
