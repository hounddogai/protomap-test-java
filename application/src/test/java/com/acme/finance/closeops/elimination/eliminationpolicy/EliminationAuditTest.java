package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationAuditTest {
    @Test
    void startsInOpen() {
        EliminationAudit item = EliminationAudits.newEliminationAudit("code-62", "label-829");
        assertEquals(EliminationAuditStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        EliminationAudit item = EliminationAudits.newEliminationAudit("code-62", "label-829");
        try {
            item.moveTo(EliminationAuditStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationAuditStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        EliminationAudit item = EliminationAudits.newEliminationAudit("code-62", "label-829");
        item.setStatus(EliminationAuditStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationAuditStatus.OPEN), "move");
    }
}
