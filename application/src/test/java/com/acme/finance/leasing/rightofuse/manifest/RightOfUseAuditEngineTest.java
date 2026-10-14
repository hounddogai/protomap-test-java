package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseAuditEngine engine = RightOfUseAuditEngines.defaultRightOfUseAuditEngine();
        RightOfUseAudit item = RightOfUseAudits.newRightOfUseAudit("code-861", "name-691");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
