package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CollateralSlotEngine engine = CollateralSlotEngines.defaultCollateralSlotEngine();
        CollateralSlot item = CollateralSlots.newCollateralSlot("code-216", "label-333");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
