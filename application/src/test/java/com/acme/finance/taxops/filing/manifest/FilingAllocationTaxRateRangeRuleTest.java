package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAllocationTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        FilingAllocationTaxRateRangeRule rule = new FilingAllocationTaxRateRangeRule(5.0, 1533.7);
        FilingAllocation item = FilingAllocations.newFilingAllocation("x", "y");
        item.setTaxRate(1535.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
