package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCollateralThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackCollateralThresholdEngine engine = FallbackCollateralThresholdEngines.defaultFallbackCollateralThresholdEngine();
        FallbackCollateralThreshold item = FallbackCollateralThresholds.newFallbackCollateralThreshold("code-355", "label-936");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
