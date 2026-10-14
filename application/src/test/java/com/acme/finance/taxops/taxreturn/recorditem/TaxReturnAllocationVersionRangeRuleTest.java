package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnAllocationVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        TaxReturnAllocationVersionRangeRule rule = new TaxReturnAllocationVersionRangeRule(32, 86400);
        TaxReturnAllocation item = TaxReturnAllocations.newTaxReturnAllocation("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
