package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualForecastDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualForecastDraftEngine engine = ManualForecastDraftEngines.defaultManualForecastDraftEngine(Flags.newRegistry());
        ManualForecastDraft item = ManualForecastDrafts.newManualForecastDraft("code-280", "name-247");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
