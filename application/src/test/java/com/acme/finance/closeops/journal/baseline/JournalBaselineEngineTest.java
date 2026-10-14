package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        JournalBaselineEngine engine = JournalBaselineEngines.defaultJournalBaselineEngine();
        JournalBaseline item = JournalBaselines.newJournalBaseline("code-384", "name-21");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
