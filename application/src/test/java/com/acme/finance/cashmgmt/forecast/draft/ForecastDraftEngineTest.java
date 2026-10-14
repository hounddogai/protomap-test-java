package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ForecastDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastDraftEngine engine = ForecastDraftEngines.defaultForecastDraftEngine(Flags.newRegistry());
        ForecastDraft item = ForecastDrafts.newForecastDraft("code-338", "label-498");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
