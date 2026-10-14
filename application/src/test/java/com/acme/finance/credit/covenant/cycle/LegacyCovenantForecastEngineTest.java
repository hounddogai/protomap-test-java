package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyCovenantForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyCovenantForecastEngine engine = LegacyCovenantForecastEngines.defaultLegacyCovenantForecastEngine(Flags.newRegistry());
        LegacyCovenantForecast item = LegacyCovenantForecasts.newLegacyCovenantForecast("code-609", "title-882");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
