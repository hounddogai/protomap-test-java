package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualPlanVersionForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualPlanVersionForecastEngine engine = ManualPlanVersionForecastEngines.defaultManualPlanVersionForecastEngine(Flags.newRegistry());
        ManualPlanVersionForecast item = ManualPlanVersionForecasts.newManualPlanVersionForecast("code-827", "title-381");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
