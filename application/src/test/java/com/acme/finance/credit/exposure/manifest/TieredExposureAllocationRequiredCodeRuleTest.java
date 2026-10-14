package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredExposureAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredExposureAllocationRequiredCodeRule rule = new TieredExposureAllocationRequiredCodeRule("tiered exposure allocation needs this field");
        TieredExposureAllocation item = TieredExposureAllocations.newTieredExposureAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
