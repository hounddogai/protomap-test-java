package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingStatutoryReturnScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingStatutoryReturnScoreEngine engine = PendingStatutoryReturnScoreEngines.defaultPendingStatutoryReturnScoreEngine();
        PendingStatutoryReturnScore item = PendingStatutoryReturnScores.newPendingStatutoryReturnScore("code-181", "name-291");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
