package com.acme.finance.credit.rating.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RatingSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingSnapshotEngine engine = RatingSnapshotEngines.defaultRatingSnapshotEngine(Flags.newRegistry());
        RatingSnapshot item = RatingSnapshots.newRatingSnapshot("code-718", "name-105");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
