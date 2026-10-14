package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScenarioDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioDraftEngine engine = ScenarioDraftEngines.defaultScenarioDraftEngine(Flags.newRegistry());
        ScenarioDraft item = ScenarioDrafts.newScenarioDraft("code-370", "label-933");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
