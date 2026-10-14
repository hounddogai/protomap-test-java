package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class JournalAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        JournalAssignmentEngine engine = JournalAssignmentEngines.defaultJournalAssignmentEngine(Flags.newRegistry());
        JournalAssignment item = JournalAssignments.newJournalAssignment("code-682", "title-659");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
