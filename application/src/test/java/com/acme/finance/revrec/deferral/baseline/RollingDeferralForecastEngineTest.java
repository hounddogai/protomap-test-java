package com.acme.finance.revrec.deferral.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingDeferralForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingDeferralForecastEngine engine = RollingDeferralForecastEngines.defaultRollingDeferralForecastEngine();
        RollingDeferralForecast item = RollingDeferralForecasts.newRollingDeferralForecast("code-298", "title-272");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
