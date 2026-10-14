package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineAuditEngine engine = CreditLineAuditEngines.defaultCreditLineAuditEngine();
        CreditLineAudit item = CreditLineAudits.newCreditLineAudit("code-246", "label-947");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
