package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictStatutoryReturnForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictStatutoryReturnForecastEngine engine = StrictStatutoryReturnForecastEngines.defaultStrictStatutoryReturnForecastEngine(Flags.newRegistry());
        StrictStatutoryReturnForecast item = StrictStatutoryReturnForecasts.newStrictStatutoryReturnForecast("code-236", "title-253");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
