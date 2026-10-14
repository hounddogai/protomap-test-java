package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultPerformanceObligationMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultPerformanceObligationMappingEngine engine = DefaultPerformanceObligationMappingEngines.defaultDefaultPerformanceObligationMappingEngine();
        DefaultPerformanceObligationMapping item = DefaultPerformanceObligationMappings.newDefaultPerformanceObligationMapping("code-870", "label-536");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
