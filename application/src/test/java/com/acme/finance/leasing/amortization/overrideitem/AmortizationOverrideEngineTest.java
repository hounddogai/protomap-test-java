package com.acme.finance.leasing.amortization.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationOverrideEngine engine = AmortizationOverrideEngines.defaultAmortizationOverrideEngine();
        AmortizationOverride item = AmortizationOverrides.newAmortizationOverride("code-739", "label-166");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
