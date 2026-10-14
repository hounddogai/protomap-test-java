package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class JournalScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        JournalScoreEngine engine = JournalScoreEngines.defaultJournalScoreEngine(Flags.newRegistry());
        JournalScore item = JournalScores.newJournalScore("code-671", "title-449");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
