package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredCollateralTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredCollateralTargetEngine engine = TieredCollateralTargetEngines.defaultTieredCollateralTargetEngine();
        TieredCollateralTarget item = TieredCollateralTargets.newTieredCollateralTarget("code-703", "label-612");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
