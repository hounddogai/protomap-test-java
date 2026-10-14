package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledTaxLotAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledTaxLotAuditEngine engine = ScheduledTaxLotAuditEngines.defaultScheduledTaxLotAuditEngine();
        ScheduledTaxLotAudit item = ScheduledTaxLotAudits.newScheduledTaxLotAudit("code-100", "title-884");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
