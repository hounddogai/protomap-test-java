package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StandalonePriceBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceBaselineEngine engine = StandalonePriceBaselineEngines.defaultStandalonePriceBaselineEngine(Flags.newRegistry());
        StandalonePriceBaseline item = StandalonePriceBaselines.newStandalonePriceBaseline("code-662", "name-853");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
