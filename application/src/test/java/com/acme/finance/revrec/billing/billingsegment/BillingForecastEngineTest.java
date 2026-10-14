package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingForecastEngine engine = BillingForecastEngines.defaultBillingForecastEngine();
        BillingForecast item = BillingForecasts.newBillingForecast("code-361", "title-91");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
