package com.acme.finance.fpna.allocation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultAllocationLedgerCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        DefaultAllocationLedgerCreatedAtRangeRule rule = new DefaultAllocationLedgerCreatedAtRangeRule(16, 255);
        DefaultAllocationLedger item = DefaultAllocationLedgers.newDefaultAllocationLedger("x", "y");
        item.setCreatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
