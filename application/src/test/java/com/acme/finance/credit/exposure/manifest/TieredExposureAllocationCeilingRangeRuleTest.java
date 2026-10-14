package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredExposureAllocationCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        TieredExposureAllocationCeilingRangeRule rule = new TieredExposureAllocationCeilingRangeRule(0.7, 3639.7);
        TieredExposureAllocation item = TieredExposureAllocations.newTieredExposureAllocation("x", "y");
        item.setCeiling(3641.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
