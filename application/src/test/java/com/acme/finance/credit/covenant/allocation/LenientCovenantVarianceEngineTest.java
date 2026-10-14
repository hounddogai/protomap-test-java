package com.acme.finance.credit.covenant.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCovenantVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientCovenantVarianceEngine engine = LenientCovenantVarianceEngines.defaultLenientCovenantVarianceEngine();
        LenientCovenantVariance item = LenientCovenantVariances.newLenientCovenantVariance("code-238", "label-178");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
