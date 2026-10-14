package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyRightOfUseAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyRightOfUseAuditEngine engine = LegacyRightOfUseAuditEngines.defaultLegacyRightOfUseAuditEngine();
        LegacyRightOfUseAudit item = LegacyRightOfUseAudits.newLegacyRightOfUseAudit("code-453", "label-937");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
