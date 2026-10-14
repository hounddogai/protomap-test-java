package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAllocationLedgerRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WeightedAllocationLedgerRequiredTitleRule rule = new WeightedAllocationLedgerRequiredTitleRule("weighted allocation ledger needs an entry");
        WeightedAllocationLedger item = WeightedAllocationLedgers.newWeightedAllocationLedger("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
