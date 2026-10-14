package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationAgreementEngine engine = PerformanceObligationAgreementEngines.defaultPerformanceObligationAgreementEngine();
        PerformanceObligationAgreement item = PerformanceObligationAgreements.newPerformanceObligationAgreement("code-253", "label-564");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
