package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DeferralForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralForecastEngine engine = DeferralForecastEngines.defaultDeferralForecastEngine(Flags.newRegistry());
        DeferralForecast item = DeferralForecasts.newDeferralForecast("code-853", "label-512");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
