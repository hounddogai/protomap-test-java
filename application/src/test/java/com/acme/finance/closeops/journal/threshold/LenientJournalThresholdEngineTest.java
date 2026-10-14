package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientJournalThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientJournalThresholdEngine engine = LenientJournalThresholdEngines.defaultLenientJournalThresholdEngine(Flags.newRegistry());
        LenientJournalThreshold item = LenientJournalThresholds.newLenientJournalThreshold("code-513", "title-348");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
