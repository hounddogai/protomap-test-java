package com.acme.finance.leasing.renewal.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualRenewalForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualRenewalForecastEngine engine = ManualRenewalForecastEngines.defaultManualRenewalForecastEngine(Flags.newRegistry());
        ManualRenewalForecast item = ManualRenewalForecasts.newManualRenewalForecast("code-106", "name-526");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
