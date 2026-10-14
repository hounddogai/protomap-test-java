package com.acme.finance.revrec.standaloneprice.pricemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientStandalonePriceManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientStandalonePriceManifestEngine engine = LenientStandalonePriceManifestEngines.defaultLenientStandalonePriceManifestEngine(Flags.newRegistry());
        LenientStandalonePriceManifest item = LenientStandalonePriceManifests.newLenientStandalonePriceManifest("code-2", "label-161");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
