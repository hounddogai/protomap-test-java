package com.acme.finance.closeops.elimination.eliminationdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictEliminationSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictEliminationSegmentEngine engine = StrictEliminationSegmentEngines.defaultStrictEliminationSegmentEngine(Flags.newRegistry());
        StrictEliminationSegment item = StrictEliminationSegments.newStrictEliminationSegment("code-86", "title-870");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
