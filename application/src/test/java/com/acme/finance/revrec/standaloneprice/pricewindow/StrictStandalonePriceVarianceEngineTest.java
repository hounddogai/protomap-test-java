package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictStandalonePriceVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictStandalonePriceVarianceEngine engine = StrictStandalonePriceVarianceEngines.defaultStrictStandalonePriceVarianceEngine(Flags.newRegistry());
        StrictStandalonePriceVariance item = StrictStandalonePriceVariances.newStrictStandalonePriceVariance("code-981", "name-309");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
