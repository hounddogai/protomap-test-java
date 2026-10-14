package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationForecastEngine engine = ReconciliationForecastEngines.defaultReconciliationForecastEngine();
        ReconciliationForecast item = ReconciliationForecasts.newReconciliationForecast("code-636", "title-477");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
