package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledReconciliationAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledReconciliationAuditEngine engine = ScheduledReconciliationAuditEngines.defaultScheduledReconciliationAuditEngine(Flags.newRegistry());
        ScheduledReconciliationAudit item = ScheduledReconciliationAudits.newScheduledReconciliationAudit("code-671", "name-149");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
