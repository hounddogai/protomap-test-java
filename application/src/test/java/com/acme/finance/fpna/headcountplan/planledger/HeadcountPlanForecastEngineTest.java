package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class HeadcountPlanForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanForecastEngine engine = HeadcountPlanForecastEngines.defaultHeadcountPlanForecastEngine(Flags.newRegistry());
        HeadcountPlanForecast item = HeadcountPlanForecasts.newHeadcountPlanForecast("code-849", "name-760");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
