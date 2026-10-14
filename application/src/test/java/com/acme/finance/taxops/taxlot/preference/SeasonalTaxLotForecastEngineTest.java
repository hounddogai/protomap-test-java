package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalTaxLotForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalTaxLotForecastEngine engine = SeasonalTaxLotForecastEngines.defaultSeasonalTaxLotForecastEngine(Flags.newRegistry());
        SeasonalTaxLotForecast item = SeasonalTaxLotForecasts.newSeasonalTaxLotForecast("code-447", "title-301");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
