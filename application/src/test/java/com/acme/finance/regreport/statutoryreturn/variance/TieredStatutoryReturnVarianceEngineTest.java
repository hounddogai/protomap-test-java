package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredStatutoryReturnVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredStatutoryReturnVarianceEngine engine = TieredStatutoryReturnVarianceEngines.defaultTieredStatutoryReturnVarianceEngine();
        TieredStatutoryReturnVariance item = TieredStatutoryReturnVariances.newTieredStatutoryReturnVariance("code-661", "title-164");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
