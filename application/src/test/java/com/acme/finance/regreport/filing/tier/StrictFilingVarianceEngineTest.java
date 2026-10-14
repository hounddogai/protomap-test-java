package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictFilingVarianceEngine engine = StrictFilingVarianceEngines.defaultStrictFilingVarianceEngine();
        StrictFilingVariance item = StrictFilingVariances.newStrictFilingVariance("code-460", "name-154");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
