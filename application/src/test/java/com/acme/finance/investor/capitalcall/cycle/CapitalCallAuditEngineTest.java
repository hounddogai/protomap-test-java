package com.acme.finance.investor.capitalcall.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CapitalCallAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallAuditEngine engine = CapitalCallAuditEngines.defaultCapitalCallAuditEngine(Flags.newRegistry());
        CapitalCallAudit item = CapitalCallAudits.newCapitalCallAudit("code-151", "label-900");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
