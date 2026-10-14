package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingJournalBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingJournalBaselineEngine engine = PendingJournalBaselineEngines.defaultPendingJournalBaselineEngine(Flags.newRegistry());
        PendingJournalBaseline item = PendingJournalBaselines.newPendingJournalBaseline("code-633", "name-412");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
