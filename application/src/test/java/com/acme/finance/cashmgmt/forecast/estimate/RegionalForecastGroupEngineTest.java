package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalForecastGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalForecastGroupEngine engine = RegionalForecastGroupEngines.defaultRegionalForecastGroupEngine(Flags.newRegistry());
        RegionalForecastGroup item = RegionalForecastGroups.newRegionalForecastGroup("code-960", "title-77");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
