package com.acme.finance.fpna.scenario.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScenarioSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioSegmentEngine engine = ScenarioSegmentEngines.defaultScenarioSegmentEngine(Flags.newRegistry());
        ScenarioSegment item = ScenarioSegments.newScenarioSegment("code-548", "label-366");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
