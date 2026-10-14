package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedPeriodCloseClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedPeriodCloseClaimEngine engine = BatchedPeriodCloseClaimEngines.defaultBatchedPeriodCloseClaimEngine(Flags.newRegistry());
        BatchedPeriodCloseClaim item = BatchedPeriodCloseClaims.newBatchedPeriodCloseClaim("code-83", "title-333");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
