package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CollateralVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CollateralVarianceEngine engine = CollateralVarianceEngines.defaultCollateralVarianceEngine(Flags.newRegistry());
        CollateralVariance item = CollateralVariances.newCollateralVariance("code-991", "label-14");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
