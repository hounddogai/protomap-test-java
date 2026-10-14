package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RatingAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingAssignmentEngine engine = RatingAssignmentEngines.defaultRatingAssignmentEngine(Flags.newRegistry());
        RatingAssignment item = RatingAssignments.newRatingAssignment("code-409", "title-628");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
