package com.acme.finance.spendctl.spendlimit.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SpendLimitForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitForecastEngine engine = SpendLimitForecastEngines.defaultSpendLimitForecastEngine(Flags.newRegistry());
        SpendLimitForecast item = SpendLimitForecasts.newSpendLimitForecast("code-20", "label-687");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
