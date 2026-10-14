package com.acme.finance.credit.collateral.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalCollateralCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalCollateralCycleEngine engine = SeasonalCollateralCycleEngines.defaultSeasonalCollateralCycleEngine(Flags.newRegistry());
        SeasonalCollateralCycle item = SeasonalCollateralCycles.newSeasonalCollateralCycle("code-98", "label-392");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
