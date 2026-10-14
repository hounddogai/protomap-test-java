package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        JournalThresholdEngine engine = JournalThresholdEngines.defaultJournalThresholdEngine();
        JournalThreshold item = JournalThresholds.newJournalThreshold("code-706", "title-146");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
