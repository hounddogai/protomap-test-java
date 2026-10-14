package com.acme.finance.closeops.journal.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedJournalAllocationTest {
    @Test
    void startsInNew() {
        CappedJournalAllocation item = CappedJournalAllocations.newCappedJournalAllocation("code-47", "name-631");
        assertEquals(CappedJournalAllocationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        CappedJournalAllocation item = CappedJournalAllocations.newCappedJournalAllocation("code-47", "name-631");
        try {
            item.moveTo(CappedJournalAllocationStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedJournalAllocationStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CappedJournalAllocation item = CappedJournalAllocations.newCappedJournalAllocation("code-47", "name-631");
        item.setStatus(CappedJournalAllocationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedJournalAllocationStatus.NEW), "move");
    }
}
