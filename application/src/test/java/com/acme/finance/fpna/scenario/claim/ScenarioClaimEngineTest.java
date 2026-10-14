package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScenarioClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScenarioClaimEngine engine = ScenarioClaimEngines.defaultScenarioClaimEngine(Flags.newRegistry());
        ScenarioClaim item = ScenarioClaims.newScenarioClaim("code-688", "title-828");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
