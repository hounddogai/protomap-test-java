package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantScoreEngine engine = CovenantScoreEngines.defaultCovenantScoreEngine(Flags.newRegistry());
        CovenantScore item = CovenantScores.newCovenantScore("code-510", "name-746");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
