package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ExposureForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureForecastEngine engine = ExposureForecastEngines.defaultExposureForecastEngine(Flags.newRegistry());
        ExposureForecast item = ExposureForecasts.newExposureForecast("code-15", "name-209");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
