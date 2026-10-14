package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientConsolidationAllocationTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        LenientConsolidationAllocationTaxRateRangeRule rule = new LenientConsolidationAllocationTaxRateRangeRule(0.6, 3818.4);
        LenientConsolidationAllocation item = LenientConsolidationAllocations.newLenientConsolidationAllocation("x", "y");
        item.setTaxRate(3819.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
