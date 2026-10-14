package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAllocationLedgerContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        WeightedAllocationLedgerContactEmailLengthRule rule = new WeightedAllocationLedgerContactEmailLengthRule(86400);
        WeightedAllocationLedger item = WeightedAllocationLedgers.newWeightedAllocationLedger("x", "y");
        item.setContactEmail("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
