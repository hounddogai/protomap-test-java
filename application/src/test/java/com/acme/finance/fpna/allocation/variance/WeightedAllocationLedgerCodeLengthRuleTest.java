package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAllocationLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedAllocationLedgerCodeLengthRule rule = new WeightedAllocationLedgerCodeLengthRule(64);
        WeightedAllocationLedger item = WeightedAllocationLedgers.newWeightedAllocationLedger("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
