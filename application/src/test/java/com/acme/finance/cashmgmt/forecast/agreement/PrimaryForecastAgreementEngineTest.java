package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryForecastAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryForecastAgreementEngine engine = PrimaryForecastAgreementEngines.defaultPrimaryForecastAgreementEngine();
        PrimaryForecastAgreement item = PrimaryForecastAgreements.newPrimaryForecastAgreement("code-599", "name-564");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
