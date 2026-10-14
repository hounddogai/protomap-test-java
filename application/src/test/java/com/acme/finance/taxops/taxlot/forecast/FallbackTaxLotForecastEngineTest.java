package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackTaxLotForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackTaxLotForecastEngine engine = FallbackTaxLotForecastEngines.defaultFallbackTaxLotForecastEngine(Flags.newRegistry());
        FallbackTaxLotForecast item = FallbackTaxLotForecasts.newFallbackTaxLotForecast("code-316", "title-89");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
