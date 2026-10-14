package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class EliminationSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationSegmentEngine engine = EliminationSegmentEngines.defaultEliminationSegmentEngine(Flags.newRegistry());
        EliminationSegment item = EliminationSegments.newEliminationSegment("code-217", "title-262");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
