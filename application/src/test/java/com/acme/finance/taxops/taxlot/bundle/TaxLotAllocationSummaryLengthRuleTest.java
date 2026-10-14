package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotAllocationSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        TaxLotAllocationSummaryLengthRule rule = new TaxLotAllocationSummaryLengthRule(16);
        TaxLotAllocation item = TaxLotAllocations.newTaxLotAllocation("x", "y");
        item.setSummary("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
