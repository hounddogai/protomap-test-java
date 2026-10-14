package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class EliminationRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationRollupEngine engine = EliminationRollupEngines.defaultEliminationRollupEngine(Flags.newRegistry());
        EliminationRollup item = EliminationRollups.newEliminationRollup("code-29", "name-264");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
