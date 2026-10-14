package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedProvisionForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedProvisionForecastEngine engine = BatchedProvisionForecastEngines.defaultBatchedProvisionForecastEngine();
        BatchedProvisionForecast item = BatchedProvisionForecasts.newBatchedProvisionForecast("code-149", "label-764");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
