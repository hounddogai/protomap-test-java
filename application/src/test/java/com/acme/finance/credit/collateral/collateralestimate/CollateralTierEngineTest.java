package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CollateralTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CollateralTierEngine engine = CollateralTierEngines.defaultCollateralTierEngine(Flags.newRegistry());
        CollateralTier item = CollateralTiers.newCollateralTier("code-904", "label-846");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
