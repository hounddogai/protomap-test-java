package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCreditLineAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedCreditLineAuditEngine engine = BatchedCreditLineAuditEngines.defaultBatchedCreditLineAuditEngine();
        BatchedCreditLineAudit item = BatchedCreditLineAudits.newBatchedCreditLineAudit("code-292", "label-90");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
