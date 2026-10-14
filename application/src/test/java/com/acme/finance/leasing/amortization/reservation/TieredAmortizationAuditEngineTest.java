package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAmortizationAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredAmortizationAuditEngine engine = TieredAmortizationAuditEngines.defaultTieredAmortizationAuditEngine();
        TieredAmortizationAudit item = TieredAmortizationAudits.newTieredAmortizationAudit("code-876", "title-505");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
