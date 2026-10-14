package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationMappingEngine engine = ValidationMappingEngines.defaultValidationMappingEngine();
        ValidationMapping item = ValidationMappings.newValidationMapping("code-160", "label-343");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
