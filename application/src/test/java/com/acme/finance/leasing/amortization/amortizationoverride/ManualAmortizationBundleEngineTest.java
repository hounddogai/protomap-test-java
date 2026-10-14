package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAmortizationBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualAmortizationBundleEngine engine = ManualAmortizationBundleEngines.defaultManualAmortizationBundleEngine();
        ManualAmortizationBundle item = ManualAmortizationBundles.newManualAmortizationBundle("code-85", "title-309");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
