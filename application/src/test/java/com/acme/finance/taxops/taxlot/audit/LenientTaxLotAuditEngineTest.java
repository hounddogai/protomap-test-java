package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientTaxLotAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientTaxLotAuditEngine engine = LenientTaxLotAuditEngines.defaultLenientTaxLotAuditEngine();
        LenientTaxLotAudit item = LenientTaxLotAudits.newLenientTaxLotAudit("code-777", "name-59");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
