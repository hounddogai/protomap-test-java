package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ForecastOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastOverrideEngine engine = ForecastOverrideEngines.defaultForecastOverrideEngine(Flags.newRegistry());
        ForecastOverride item = ForecastOverrides.newForecastOverride("code-978", "name-955");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
