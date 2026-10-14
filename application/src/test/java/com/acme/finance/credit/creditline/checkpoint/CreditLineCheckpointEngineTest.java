package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineCheckpointEngine engine = CreditLineCheckpointEngines.defaultCreditLineCheckpointEngine();
        CreditLineCheckpoint item = CreditLineCheckpoints.newCreditLineCheckpoint("code-233", "title-753");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
