package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RatingProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingProfileEngine engine = RatingProfileEngines.defaultRatingProfileEngine(Flags.newRegistry());
        RatingProfile item = RatingProfiles.newRatingProfile("code-433", "title-85");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
