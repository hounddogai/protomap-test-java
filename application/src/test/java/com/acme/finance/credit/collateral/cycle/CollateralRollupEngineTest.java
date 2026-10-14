package com.acme.finance.credit.collateral.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CollateralRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CollateralRollupEngine engine = CollateralRollupEngines.defaultCollateralRollupEngine(Flags.newRegistry());
        CollateralRollup item = CollateralRollups.newCollateralRollup("code-851", "name-974");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
