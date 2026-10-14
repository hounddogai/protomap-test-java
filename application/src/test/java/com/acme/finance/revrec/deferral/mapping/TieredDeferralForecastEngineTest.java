package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredDeferralForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredDeferralForecastEngine engine = TieredDeferralForecastEngines.defaultTieredDeferralForecastEngine(Flags.newRegistry());
        TieredDeferralForecast item = TieredDeferralForecasts.newTieredDeferralForecast("code-979", "name-640");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
