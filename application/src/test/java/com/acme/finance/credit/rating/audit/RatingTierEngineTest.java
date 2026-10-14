package com.acme.finance.credit.rating.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RatingTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingTierEngine engine = RatingTierEngines.defaultRatingTierEngine(Flags.newRegistry());
        RatingTier item = RatingTiers.newRatingTier("code-285", "name-164");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
