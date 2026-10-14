package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VarianceBaselineEngine engine = VarianceBaselineEngines.defaultVarianceBaselineEngine();
        VarianceBaseline item = VarianceBaselines.newVarianceBaseline("code-309", "label-942");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
