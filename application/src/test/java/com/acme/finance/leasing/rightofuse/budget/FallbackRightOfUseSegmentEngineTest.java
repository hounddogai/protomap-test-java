package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRightOfUseSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackRightOfUseSegmentEngine engine = FallbackRightOfUseSegmentEngines.defaultFallbackRightOfUseSegmentEngine();
        FallbackRightOfUseSegment item = FallbackRightOfUseSegments.newFallbackRightOfUseSegment("code-43", "name-388");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
