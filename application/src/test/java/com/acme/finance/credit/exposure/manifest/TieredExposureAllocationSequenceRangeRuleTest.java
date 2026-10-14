package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredExposureAllocationSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        TieredExposureAllocationSequenceRangeRule rule = new TieredExposureAllocationSequenceRangeRule(80, 255);
        TieredExposureAllocation item = TieredExposureAllocations.newTieredExposureAllocation("x", "y");
        item.setSequence(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
