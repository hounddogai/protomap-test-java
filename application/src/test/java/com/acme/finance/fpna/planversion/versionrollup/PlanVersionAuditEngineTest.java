package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PlanVersionAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionAuditEngine engine = PlanVersionAuditEngines.defaultPlanVersionAuditEngine(Flags.newRegistry());
        PlanVersionAudit item = PlanVersionAudits.newPlanVersionAudit("code-367", "title-382");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
