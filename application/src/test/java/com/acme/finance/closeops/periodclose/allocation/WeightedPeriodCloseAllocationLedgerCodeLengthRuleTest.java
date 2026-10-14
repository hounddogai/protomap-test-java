package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPeriodCloseAllocationLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        WeightedPeriodCloseAllocationLedgerCodeLengthRule rule = new WeightedPeriodCloseAllocationLedgerCodeLengthRule(1000);
        WeightedPeriodCloseAllocation item = WeightedPeriodCloseAllocations.newWeightedPeriodCloseAllocation("x", "y");
        item.setLedgerCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
