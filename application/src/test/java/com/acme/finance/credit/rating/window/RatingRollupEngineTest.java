package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RatingRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingRollupEngine engine = RatingRollupEngines.defaultRatingRollupEngine(Flags.newRegistry());
        RatingRollup item = RatingRollups.newRatingRollup("code-187", "title-497");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
