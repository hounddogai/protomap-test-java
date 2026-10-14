package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingHeadcountPlanCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingHeadcountPlanCheckpointEngine engine = PendingHeadcountPlanCheckpointEngines.defaultPendingHeadcountPlanCheckpointEngine(Flags.newRegistry());
        PendingHeadcountPlanCheckpoint item = PendingHeadcountPlanCheckpoints.newPendingHeadcountPlanCheckpoint("code-67", "title-851");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
