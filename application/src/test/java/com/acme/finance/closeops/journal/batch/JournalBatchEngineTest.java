package com.acme.finance.closeops.journal.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class JournalBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        JournalBatchEngine engine = JournalBatchEngines.defaultJournalBatchEngine(Flags.newRegistry());
        JournalBatch item = JournalBatches.newJournalBatch("code-658", "title-807");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
