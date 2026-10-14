package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedRatingBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedRatingBatchEngine engine = BatchedRatingBatchEngines.defaultBatchedRatingBatchEngine(Flags.newRegistry());
        BatchedRatingBatch item = BatchedRatingBatches.newBatchedRatingBatch("code-772", "name-167");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
