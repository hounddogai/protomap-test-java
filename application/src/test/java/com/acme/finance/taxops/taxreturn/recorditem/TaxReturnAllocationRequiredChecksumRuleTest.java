package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnAllocationRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        TaxReturnAllocationRequiredChecksumRule rule = new TaxReturnAllocationRequiredChecksumRule("tax return allocation needs an entry");
        TaxReturnAllocation item = TaxReturnAllocations.newTaxReturnAllocation("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
