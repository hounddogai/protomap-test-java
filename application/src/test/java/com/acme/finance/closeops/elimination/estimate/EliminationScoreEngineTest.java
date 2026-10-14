package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class EliminationScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationScoreEngine engine = EliminationScoreEngines.defaultEliminationScoreEngine(Flags.newRegistry());
        EliminationScore item = EliminationScores.newEliminationScore("code-832", "title-518");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
