package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryStandalonePriceScoreEngine engine = PrimaryStandalonePriceScoreEngines.defaultPrimaryStandalonePriceScoreEngine(Flags.newRegistry());
        PrimaryStandalonePriceScore item = PrimaryStandalonePriceScores.newPrimaryStandalonePriceScore("code-574", "label-789");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
