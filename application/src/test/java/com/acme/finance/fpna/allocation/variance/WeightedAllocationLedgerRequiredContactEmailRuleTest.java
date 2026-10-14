package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAllocationLedgerRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        WeightedAllocationLedgerRequiredContactEmailRule rule = new WeightedAllocationLedgerRequiredContactEmailRule("weighted allocation ledger needs this field");
        WeightedAllocationLedger item = WeightedAllocationLedgers.newWeightedAllocationLedger("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
