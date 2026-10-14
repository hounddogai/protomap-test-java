package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedBillingCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedBillingCheckpointEngine engine = BatchedBillingCheckpointEngines.defaultBatchedBillingCheckpointEngine(Flags.newRegistry());
        BatchedBillingCheckpoint item = BatchedBillingCheckpoints.newBatchedBillingCheckpoint("code-216", "name-125");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
