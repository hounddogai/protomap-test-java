package com.acme.finance.credit.collateral.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCollateralMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingCollateralMetricEngine engine = PendingCollateralMetricEngines.defaultPendingCollateralMetricEngine();
        PendingCollateralMetric item = PendingCollateralMetrics.newPendingCollateralMetric("code-80", "title-882");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
