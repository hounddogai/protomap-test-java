package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCommitmentAuditTest {
    @Test
    void startsInOpen() {
        DefaultCommitmentAudit item = DefaultCommitmentAudits.newDefaultCommitmentAudit("code-836", "name-222");
        assertEquals(DefaultCommitmentAuditStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        DefaultCommitmentAudit item = DefaultCommitmentAudits.newDefaultCommitmentAudit("code-836", "name-222");
        try {
            item.moveTo(DefaultCommitmentAuditStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultCommitmentAuditStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DefaultCommitmentAudit item = DefaultCommitmentAudits.newDefaultCommitmentAudit("code-836", "name-222");
        item.setStatus(DefaultCommitmentAuditStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultCommitmentAuditStatus.OPEN), "move");
    }
}
