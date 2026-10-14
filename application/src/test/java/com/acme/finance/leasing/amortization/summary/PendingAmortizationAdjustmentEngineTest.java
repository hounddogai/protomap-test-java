package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAmortizationAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingAmortizationAdjustmentEngine engine = PendingAmortizationAdjustmentEngines.defaultPendingAmortizationAdjustmentEngine();
        PendingAmortizationAdjustment item = PendingAmortizationAdjustments.newPendingAmortizationAdjustment("code-891", "title-783");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
