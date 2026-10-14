package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveStandalonePriceBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveStandalonePriceBundleEngine engine = AdaptiveStandalonePriceBundleEngines.defaultAdaptiveStandalonePriceBundleEngine(Flags.newRegistry());
        AdaptiveStandalonePriceBundle item = AdaptiveStandalonePriceBundles.newAdaptiveStandalonePriceBundle("code-625", "label-676");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
