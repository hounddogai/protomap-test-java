package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultForecastTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultForecastTierEngine engine = DefaultForecastTierEngines.defaultDefaultForecastTierEngine(Flags.newRegistry());
        DefaultForecastTier item = DefaultForecastTiers.newDefaultForecastTier("code-615", "label-757");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
