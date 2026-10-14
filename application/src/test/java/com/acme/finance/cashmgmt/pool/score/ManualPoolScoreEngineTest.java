package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualPoolScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualPoolScoreEngine engine = ManualPoolScoreEngines.defaultManualPoolScoreEngine(Flags.newRegistry());
        ManualPoolScore item = ManualPoolScores.newManualPoolScore("code-289", "title-89");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
