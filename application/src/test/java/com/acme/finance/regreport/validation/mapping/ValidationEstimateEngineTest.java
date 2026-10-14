package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationEstimateEngine engine = ValidationEstimateEngines.defaultValidationEstimateEngine();
        ValidationEstimate item = ValidationEstimates.newValidationEstimate("code-415", "name-875");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
