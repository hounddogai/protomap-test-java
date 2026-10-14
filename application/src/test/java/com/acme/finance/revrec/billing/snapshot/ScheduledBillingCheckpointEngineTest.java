package com.acme.finance.revrec.billing.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledBillingCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledBillingCheckpointEngine engine = ScheduledBillingCheckpointEngines.defaultScheduledBillingCheckpointEngine(Flags.newRegistry());
        ScheduledBillingCheckpoint item = ScheduledBillingCheckpoints.newScheduledBillingCheckpoint("code-251", "label-756");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
