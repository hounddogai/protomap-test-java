package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledCovenantAuditTest {
    @Test
    void startsInProposed() {
        ScheduledCovenantAudit item = ScheduledCovenantAudits.newScheduledCovenantAudit("code-766", "label-659");
        assertEquals(ScheduledCovenantAuditStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ScheduledCovenantAudit item = ScheduledCovenantAudits.newScheduledCovenantAudit("code-766", "label-659");
        try {
            item.moveTo(ScheduledCovenantAuditStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledCovenantAuditStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduledCovenantAudit item = ScheduledCovenantAudits.newScheduledCovenantAudit("code-766", "label-659");
        item.setStatus(ScheduledCovenantAuditStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledCovenantAuditStatus.PROPOSED), "move");
    }
}
