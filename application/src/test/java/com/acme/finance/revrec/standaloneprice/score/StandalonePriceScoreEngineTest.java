package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StandalonePriceScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceScoreEngine engine = StandalonePriceScoreEngines.defaultStandalonePriceScoreEngine(Flags.newRegistry());
        StandalonePriceScore item = StandalonePriceScores.newStandalonePriceScore("code-238", "title-688");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
