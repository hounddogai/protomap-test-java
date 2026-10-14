package com.acme.finance.fpna.allocation.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationLedgerInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        AllocationLedgerInterestRateRangeRule rule = new AllocationLedgerInterestRateRangeRule(6.4, 2249.5);
        AllocationLedger item = AllocationLedgers.newAllocationLedger("x", "y");
        item.setInterestRate(2251.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
