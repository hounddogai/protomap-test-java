package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RatingSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingSegmentEngine engine = RatingSegmentEngines.defaultRatingSegmentEngine(Flags.newRegistry());
        RatingSegment item = RatingSegments.newRatingSegment("code-857", "name-446");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
