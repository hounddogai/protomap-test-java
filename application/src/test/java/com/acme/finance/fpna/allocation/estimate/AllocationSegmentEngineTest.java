package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationSegmentEngine engine = AllocationSegmentEngines.defaultAllocationSegmentEngine(Flags.newRegistry());
        AllocationSegment item = AllocationSegments.newAllocationSegment("code-651", "name-662");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
