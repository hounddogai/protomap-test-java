package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredExposureAllocationSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        TieredExposureAllocationSegmentLengthRule rule = new TieredExposureAllocationSegmentLengthRule(80);
        TieredExposureAllocation item = TieredExposureAllocations.newTieredExposureAllocation("x", "y");
        item.setSegment("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
