package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDriverVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedDriverVarianceEngine engine = CappedDriverVarianceEngines.defaultCappedDriverVarianceEngine();
        CappedDriverVariance item = CappedDriverVariances.newCappedDriverVariance("code-393", "label-773");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
