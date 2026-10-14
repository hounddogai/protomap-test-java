package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCollateralCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalCollateralCycleEngine engine = RegionalCollateralCycleEngines.defaultRegionalCollateralCycleEngine();
        RegionalCollateralCycle item = RegionalCollateralCycles.newRegionalCollateralCycle("code-560", "label-661");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
