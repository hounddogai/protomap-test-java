package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationEstimateEngine engine = AmortizationEstimateEngines.defaultAmortizationEstimateEngine();
        AmortizationEstimate item = AmortizationEstimates.newAmortizationEstimate("code-962", "label-755");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
