package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPeriodCloseAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedPeriodCloseAllocationCodeLengthRule rule = new WeightedPeriodCloseAllocationCodeLengthRule(1000);
        WeightedPeriodCloseAllocation item = WeightedPeriodCloseAllocations.newWeightedPeriodCloseAllocation("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
