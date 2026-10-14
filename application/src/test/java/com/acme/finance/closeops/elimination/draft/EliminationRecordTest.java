package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationRecordTest {
    @Test
    void startsInProposed() {
        EliminationRecord item = EliminationRecords.newEliminationRecord("code-433", "title-490");
        assertEquals(EliminationRecordStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        EliminationRecord item = EliminationRecords.newEliminationRecord("code-433", "title-490");
        try {
            item.moveTo(EliminationRecordStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationRecordStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        EliminationRecord item = EliminationRecords.newEliminationRecord("code-433", "title-490");
        item.setStatus(EliminationRecordStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationRecordStatus.PROPOSED), "move");
    }
}
