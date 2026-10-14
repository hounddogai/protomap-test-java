package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCovenantNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedCovenantNoticeEngine engine = BatchedCovenantNoticeEngines.defaultBatchedCovenantNoticeEngine();
        BatchedCovenantNotice item = BatchedCovenantNotices.newBatchedCovenantNotice("code-399", "name-289");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
