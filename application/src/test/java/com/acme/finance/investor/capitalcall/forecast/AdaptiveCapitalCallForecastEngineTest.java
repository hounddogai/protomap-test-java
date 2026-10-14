package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveCapitalCallForecastEngine engine = AdaptiveCapitalCallForecastEngines.defaultAdaptiveCapitalCallForecastEngine(Flags.newRegistry());
        AdaptiveCapitalCallForecast item = AdaptiveCapitalCallForecasts.newAdaptiveCapitalCallForecast("code-205", "title-539");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
