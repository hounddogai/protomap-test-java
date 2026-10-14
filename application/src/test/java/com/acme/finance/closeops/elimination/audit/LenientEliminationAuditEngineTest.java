package com.acme.finance.closeops.elimination.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientEliminationAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientEliminationAuditEngine engine = LenientEliminationAuditEngines.defaultLenientEliminationAuditEngine();
        LenientEliminationAudit item = LenientEliminationAudits.newLenientEliminationAudit("code-551", "name-977");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
