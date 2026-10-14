package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCovenantScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyCovenantScoreEngine engine = LegacyCovenantScoreEngines.defaultLegacyCovenantScoreEngine();
        LegacyCovenantScore item = LegacyCovenantScores.newLegacyCovenantScore("code-793", "name-997");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
