package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedTaxReturnForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedTaxReturnForecastEngine engine = WeightedTaxReturnForecastEngines.defaultWeightedTaxReturnForecastEngine(Flags.newRegistry());
        WeightedTaxReturnForecast item = WeightedTaxReturnForecasts.newWeightedTaxReturnForecast("code-99", "label-268");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
