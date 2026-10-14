package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryEliminationCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryEliminationCycleEngine engine = PrimaryEliminationCycleEngines.defaultPrimaryEliminationCycleEngine();
        PrimaryEliminationCycle item = PrimaryEliminationCycles.newPrimaryEliminationCycle("code-943", "label-853");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
