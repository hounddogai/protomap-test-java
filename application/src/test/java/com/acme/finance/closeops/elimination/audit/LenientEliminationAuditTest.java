package com.acme.finance.closeops.elimination.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientEliminationAuditTest {
    @Test
    void startsInProposed() {
        LenientEliminationAudit item = LenientEliminationAudits.newLenientEliminationAudit("code-551", "name-977");
        assertEquals(LenientEliminationAuditStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        LenientEliminationAudit item = LenientEliminationAudits.newLenientEliminationAudit("code-551", "name-977");
        try {
            item.moveTo(LenientEliminationAuditStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientEliminationAuditStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LenientEliminationAudit item = LenientEliminationAudits.newLenientEliminationAudit("code-551", "name-977");
        item.setStatus(LenientEliminationAuditStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientEliminationAuditStatus.PROPOSED), "move");
    }
}
