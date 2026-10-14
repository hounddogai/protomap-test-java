package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RatingEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingEntryEngine engine = RatingEntryEngines.defaultRatingEntryEngine(Flags.newRegistry());
        RatingEntry item = RatingEntries.newRatingEntry("code-254", "title-254");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
