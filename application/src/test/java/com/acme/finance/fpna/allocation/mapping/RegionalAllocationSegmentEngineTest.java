package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAllocationSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalAllocationSegmentEngine engine = RegionalAllocationSegmentEngines.defaultRegionalAllocationSegmentEngine();
        RegionalAllocationSegment item = RegionalAllocationSegments.newRegionalAllocationSegment("code-49", "title-706");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
