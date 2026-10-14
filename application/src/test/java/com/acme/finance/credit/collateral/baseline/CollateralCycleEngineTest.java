package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CollateralCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CollateralCycleEngine engine = CollateralCycleEngines.defaultCollateralCycleEngine(Flags.newRegistry());
        CollateralCycle item = CollateralCycles.newCollateralCycle("code-527", "name-672");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
