package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StandalonePriceDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceDigestEngine engine = StandalonePriceDigestEngines.defaultStandalonePriceDigestEngine(Flags.newRegistry());
        StandalonePriceDigest item = StandalonePriceDigests.newStandalonePriceDigest("code-929", "name-276");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
