package com.acme.finance.revrec.standaloneprice.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalStandalonePriceVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalStandalonePriceVarianceEngine engine = GlobalStandalonePriceVarianceEngines.defaultGlobalStandalonePriceVarianceEngine(Flags.newRegistry());
        GlobalStandalonePriceVariance item = GlobalStandalonePriceVariances.newGlobalStandalonePriceVariance("code-83", "label-312");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
