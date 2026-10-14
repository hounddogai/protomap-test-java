package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedForecastVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedForecastVarianceEngine engine = WeightedForecastVarianceEngines.defaultWeightedForecastVarianceEngine(Flags.newRegistry());
        WeightedForecastVariance item = WeightedForecastVariances.newWeightedForecastVariance("code-469", "label-903");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
