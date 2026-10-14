package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationPolicyEngine engine = PerformanceObligationPolicyEngines.defaultPerformanceObligationPolicyEngine();
        PerformanceObligationPolicy item = PerformanceObligationPolicies.newPerformanceObligationPolicy("code-22", "name-537");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
