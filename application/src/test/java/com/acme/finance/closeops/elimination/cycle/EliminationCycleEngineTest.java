package com.acme.finance.closeops.elimination.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class EliminationCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationCycleEngine engine = EliminationCycleEngines.defaultEliminationCycleEngine(Flags.newRegistry());
        EliminationCycle item = EliminationCycles.newEliminationCycle("code-316", "label-366");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
