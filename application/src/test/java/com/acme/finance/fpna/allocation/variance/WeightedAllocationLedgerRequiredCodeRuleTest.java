package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAllocationLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedAllocationLedgerRequiredCodeRule rule = new WeightedAllocationLedgerRequiredCodeRule("weighted allocation ledger needs this field");
        WeightedAllocationLedger item = WeightedAllocationLedgers.newWeightedAllocationLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
