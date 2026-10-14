package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class EliminationAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationAuditEngine engine = EliminationAuditEngines.defaultEliminationAuditEngine(Flags.newRegistry());
        EliminationAudit item = EliminationAudits.newEliminationAudit("code-62", "label-829");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
