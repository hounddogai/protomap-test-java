package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedContractForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedContractForecastEngine engine = BatchedContractForecastEngines.defaultBatchedContractForecastEngine();
        BatchedContractForecast item = BatchedContractForecasts.newBatchedContractForecast("code-389", "name-740");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
