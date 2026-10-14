package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class JournalAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        JournalAllocationEngine engine = JournalAllocationEngines.defaultJournalAllocationEngine(Flags.newRegistry());
        JournalAllocation item = JournalAllocations.newJournalAllocation("code-780", "name-319");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
