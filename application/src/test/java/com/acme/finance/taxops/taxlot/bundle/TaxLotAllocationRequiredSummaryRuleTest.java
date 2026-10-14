package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotAllocationRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        TaxLotAllocationRequiredSummaryRule rule = new TaxLotAllocationRequiredSummaryRule("tax lot allocation needs an entry");
        TaxLotAllocation item = TaxLotAllocations.newTaxLotAllocation("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
