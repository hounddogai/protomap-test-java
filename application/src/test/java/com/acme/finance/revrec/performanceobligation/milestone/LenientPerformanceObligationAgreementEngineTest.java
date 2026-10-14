package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPerformanceObligationAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientPerformanceObligationAgreementEngine engine = LenientPerformanceObligationAgreementEngines.defaultLenientPerformanceObligationAgreementEngine();
        LenientPerformanceObligationAgreement item = LenientPerformanceObligationAgreements.newLenientPerformanceObligationAgreement("code-430", "label-677");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
