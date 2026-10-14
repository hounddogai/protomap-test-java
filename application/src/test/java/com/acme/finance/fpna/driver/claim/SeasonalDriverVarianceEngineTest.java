package com.acme.finance.fpna.driver.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalDriverVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalDriverVarianceEngine engine = SeasonalDriverVarianceEngines.defaultSeasonalDriverVarianceEngine(Flags.newRegistry());
        SeasonalDriverVariance item = SeasonalDriverVariances.newSeasonalDriverVariance("code-149", "title-252");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
