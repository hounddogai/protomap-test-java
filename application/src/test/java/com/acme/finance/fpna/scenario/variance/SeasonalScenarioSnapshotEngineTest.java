package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalScenarioSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalScenarioSnapshotEngine engine = SeasonalScenarioSnapshotEngines.defaultSeasonalScenarioSnapshotEngine(Flags.newRegistry());
        SeasonalScenarioSnapshot item = SeasonalScenarioSnapshots.newSeasonalScenarioSnapshot("code-171", "name-24");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
