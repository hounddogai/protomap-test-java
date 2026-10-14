package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientConsolidationAllocationRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        LenientConsolidationAllocationRequiredChecksumRule rule = new LenientConsolidationAllocationRequiredChecksumRule("lenient consolidation allocation needs a value");
        LenientConsolidationAllocation item = LenientConsolidationAllocations.newLenientConsolidationAllocation("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
