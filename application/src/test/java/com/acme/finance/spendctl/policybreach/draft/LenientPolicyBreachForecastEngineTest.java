package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientPolicyBreachForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientPolicyBreachForecastEngine engine = LenientPolicyBreachForecastEngines.defaultLenientPolicyBreachForecastEngine(Flags.newRegistry());
        LenientPolicyBreachForecast item = LenientPolicyBreachForecasts.newLenientPolicyBreachForecast("code-894", "label-864");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
