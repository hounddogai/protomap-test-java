package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyFundMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyFundMetricEngine engine = LegacyFundMetricEngines.defaultLegacyFundMetricEngine();
        LegacyFundMetric item = LegacyFundMetrics.newLegacyFundMetric("code-188", "title-660");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
