package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalAllocationTest {
    @Test
    void startsInProposed() {
        JournalAllocation item = JournalAllocations.newJournalAllocation("code-780", "name-319");
        assertEquals(JournalAllocationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        JournalAllocation item = JournalAllocations.newJournalAllocation("code-780", "name-319");
        try {
            item.moveTo(JournalAllocationStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalAllocationStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        JournalAllocation item = JournalAllocations.newJournalAllocation("code-780", "name-319");
        item.setStatus(JournalAllocationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalAllocationStatus.PROPOSED), "move");
    }
}
