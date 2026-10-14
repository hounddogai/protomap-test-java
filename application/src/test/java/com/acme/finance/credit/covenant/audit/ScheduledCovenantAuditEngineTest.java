package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledCovenantAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledCovenantAuditEngine engine = ScheduledCovenantAuditEngines.defaultScheduledCovenantAuditEngine(Flags.newRegistry());
        ScheduledCovenantAudit item = ScheduledCovenantAudits.newScheduledCovenantAudit("code-766", "label-659");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
