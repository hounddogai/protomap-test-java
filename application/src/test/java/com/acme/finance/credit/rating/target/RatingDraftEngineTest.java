package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RatingDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingDraftEngine engine = RatingDraftEngines.defaultRatingDraftEngine(Flags.newRegistry());
        RatingDraft item = RatingDrafts.newRatingDraft("code-287", "label-143");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
