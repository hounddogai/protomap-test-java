package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CollateralBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CollateralBatchEngine engine = CollateralBatchEngines.defaultCollateralBatchEngine(Flags.newRegistry());
        CollateralBatch item = CollateralBatches.newCollateralBatch("code-386", "name-73");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
