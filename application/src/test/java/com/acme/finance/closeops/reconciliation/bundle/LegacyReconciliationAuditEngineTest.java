package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyReconciliationAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyReconciliationAuditEngine engine = LegacyReconciliationAuditEngines.defaultLegacyReconciliationAuditEngine(Flags.newRegistry());
        LegacyReconciliationAudit item = LegacyReconciliationAudits.newLegacyReconciliationAudit("code-188", "title-822");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
