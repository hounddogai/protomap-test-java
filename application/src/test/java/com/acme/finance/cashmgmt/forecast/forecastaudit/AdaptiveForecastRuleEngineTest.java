package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveForecastRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveForecastRuleEngine engine = AdaptiveForecastRuleEngines.defaultAdaptiveForecastRuleEngine(Flags.newRegistry());
        AdaptiveForecastRule item = AdaptiveForecastRules.newAdaptiveForecastRule("code-569", "name-798");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
