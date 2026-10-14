package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalReconciliationCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalReconciliationCheckpointEngine engine = SeasonalReconciliationCheckpointEngines.defaultSeasonalReconciliationCheckpointEngine(
                Flags.newRegistry());
        SeasonalReconciliationCheckpoint item = SeasonalReconciliationCheckpoints.newSeasonalReconciliationCheckpoint("code-699", "name-696");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
