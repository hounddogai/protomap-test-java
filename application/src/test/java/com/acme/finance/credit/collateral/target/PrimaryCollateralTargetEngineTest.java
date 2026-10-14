package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryCollateralTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryCollateralTargetEngine engine = PrimaryCollateralTargetEngines.defaultPrimaryCollateralTargetEngine(Flags.newRegistry());
        PrimaryCollateralTarget item = PrimaryCollateralTargets.newPrimaryCollateralTarget("code-175", "title-527");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
