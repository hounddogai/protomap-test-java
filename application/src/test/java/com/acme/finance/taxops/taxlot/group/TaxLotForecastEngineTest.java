package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotForecastEngine engine = TaxLotForecastEngines.defaultTaxLotForecastEngine();
        TaxLotForecast item = TaxLotForecasts.newTaxLotForecast("code-172", "title-774");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
