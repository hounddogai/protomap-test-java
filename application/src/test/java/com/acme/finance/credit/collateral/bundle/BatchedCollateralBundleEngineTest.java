package com.acme.finance.credit.collateral.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedCollateralBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedCollateralBundleEngine engine = BatchedCollateralBundleEngines.defaultBatchedCollateralBundleEngine(Flags.newRegistry());
        BatchedCollateralBundle item = BatchedCollateralBundles.newBatchedCollateralBundle("code-561", "name-318");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
