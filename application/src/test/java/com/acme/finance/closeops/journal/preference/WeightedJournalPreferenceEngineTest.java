package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedJournalPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedJournalPreferenceEngine engine = WeightedJournalPreferenceEngines.defaultWeightedJournalPreferenceEngine();
        WeightedJournalPreference item = WeightedJournalPreferences.newWeightedJournalPreference("code-561", "name-60");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
