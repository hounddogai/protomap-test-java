package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ForecastAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastAgreementEngine engine = ForecastAgreementEngines.defaultForecastAgreementEngine(Flags.newRegistry());
        ForecastAgreement item = ForecastAgreements.newForecastAgreement("code-276", "label-144");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
