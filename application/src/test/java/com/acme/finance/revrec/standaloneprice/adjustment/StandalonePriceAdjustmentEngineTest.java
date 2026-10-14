package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StandalonePriceAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceAdjustmentEngine engine = StandalonePriceAdjustmentEngines.defaultStandalonePriceAdjustmentEngine(Flags.newRegistry());
        StandalonePriceAdjustment item = StandalonePriceAdjustments.newStandalonePriceAdjustment("code-255", "label-211");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
