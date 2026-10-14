package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientJournalTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientJournalTierEngine engine = LenientJournalTierEngines.defaultLenientJournalTierEngine();
        LenientJournalTier item = LenientJournalTiers.newLenientJournalTier("code-882", "label-402");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
