package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationLedgerRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        AllocationLedgerRetriesRangeRule rule = new AllocationLedgerRetriesRangeRule(32, 80);
        AllocationLedger item = AllocationLedgers.newAllocationLedger("x", "y");
        item.setRetries(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
