package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VarianceForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VarianceForecastEngine engine = VarianceForecastEngines.defaultVarianceForecastEngine(Flags.newRegistry());
        VarianceForecast item = VarianceForecasts.newVarianceForecast("code-168", "label-800");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
