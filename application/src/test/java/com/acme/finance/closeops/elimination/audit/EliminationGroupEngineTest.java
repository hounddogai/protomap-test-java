package com.acme.finance.closeops.elimination.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class EliminationGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationGroupEngine engine = EliminationGroupEngines.defaultEliminationGroupEngine(Flags.newRegistry());
        EliminationGroup item = EliminationGroups.newEliminationGroup("code-92", "label-341");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
