package com.acme.finance.closeops.elimination.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedEliminationCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedEliminationCheckpointEngine engine = CappedEliminationCheckpointEngines.defaultCappedEliminationCheckpointEngine(Flags.newRegistry());
        CappedEliminationCheckpoint item = CappedEliminationCheckpoints.newCappedEliminationCheckpoint("code-517", "label-722");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
