package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingStandalonePriceScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingStandalonePriceScoreEngine engine = RollingStandalonePriceScoreEngines.defaultRollingStandalonePriceScoreEngine();
        RollingStandalonePriceScore item = RollingStandalonePriceScores.newRollingStandalonePriceScore("code-93", "name-609");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
