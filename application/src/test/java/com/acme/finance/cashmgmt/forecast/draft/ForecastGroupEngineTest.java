package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ForecastGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastGroupEngine engine = ForecastGroupEngines.defaultForecastGroupEngine(Flags.newRegistry());
        ForecastGroup item = ForecastGroups.newForecastGroup("code-796", "label-925");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
