package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredExposureAllocationRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        TieredExposureAllocationRequiredSegmentRule rule = new TieredExposureAllocationRequiredSegmentRule("tiered exposure allocation needs this field");
        TieredExposureAllocation item = TieredExposureAllocations.newTieredExposureAllocation("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
