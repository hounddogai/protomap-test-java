package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RightOfUseForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseForecastEngine engine = RightOfUseForecastEngines.defaultRightOfUseForecastEngine(Flags.newRegistry());
        RightOfUseForecast item = RightOfUseForecasts.newRightOfUseForecast("code-908", "name-354");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
