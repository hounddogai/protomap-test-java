package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantAuditEngine engine = CovenantAuditEngines.defaultCovenantAuditEngine(Flags.newRegistry());
        CovenantAudit item = CovenantAudits.newCovenantAudit("code-262", "name-787");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
