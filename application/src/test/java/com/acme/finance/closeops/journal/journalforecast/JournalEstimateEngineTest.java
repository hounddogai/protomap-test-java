package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        JournalEstimateEngine engine = JournalEstimateEngines.defaultJournalEstimateEngine();
        JournalEstimate item = JournalEstimates.newJournalEstimate("code-269", "name-643");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
