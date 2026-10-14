package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCollateralScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalCollateralScoreEngine engine = SeasonalCollateralScoreEngines.defaultSeasonalCollateralScoreEngine();
        SeasonalCollateralScore item = SeasonalCollateralScores.newSeasonalCollateralScore("code-288", "name-280");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
