package com.acme.finance.regreport.filing.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingAuditEngine engine = FilingAuditEngines.defaultFilingAuditEngine();
        FilingAudit item = FilingAudits.newFilingAudit("code-819", "name-121");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
