package com.acme.finance.fpna.allocation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultAllocationLedgerThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        DefaultAllocationLedgerThresholdRangeRule rule = new DefaultAllocationLedgerThresholdRangeRule(6.0, 1421.9);
        DefaultAllocationLedger item = DefaultAllocationLedgers.newDefaultAllocationLedger("x", "y");
        item.setThreshold(1423.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
