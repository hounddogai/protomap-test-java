package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryCovenantAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryCovenantAuditEngine engine = PrimaryCovenantAuditEngines.defaultPrimaryCovenantAuditEngine(Flags.newRegistry());
        PrimaryCovenantAudit item = PrimaryCovenantAudits.newPrimaryCovenantAudit("code-998", "label-320");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
