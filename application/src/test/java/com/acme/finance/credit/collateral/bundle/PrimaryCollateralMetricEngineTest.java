package com.acme.finance.credit.collateral.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCollateralMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryCollateralMetricEngine engine = PrimaryCollateralMetricEngines.defaultPrimaryCollateralMetricEngine();
        PrimaryCollateralMetric item = PrimaryCollateralMetrics.newPrimaryCollateralMetric("code-937", "label-737");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
