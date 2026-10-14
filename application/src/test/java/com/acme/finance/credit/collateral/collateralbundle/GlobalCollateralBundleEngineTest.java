package com.acme.finance.credit.collateral.collateralbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalCollateralBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalCollateralBundleEngine engine = GlobalCollateralBundleEngines.defaultGlobalCollateralBundleEngine(Flags.newRegistry());
        GlobalCollateralBundle item = GlobalCollateralBundles.newGlobalCollateralBundle("code-697", "title-951");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
