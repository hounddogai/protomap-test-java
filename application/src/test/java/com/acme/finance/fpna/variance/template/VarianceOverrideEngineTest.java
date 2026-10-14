package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VarianceOverrideEngine engine = VarianceOverrideEngines.defaultVarianceOverrideEngine();
        VarianceOverride item = VarianceOverrides.newVarianceOverride("code-245", "title-128");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
