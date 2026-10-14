package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCovenantAuditTest {
    @Test
    void startsInRequested() {
        PrimaryCovenantAudit item = PrimaryCovenantAudits.newPrimaryCovenantAudit("code-998", "label-320");
        assertEquals(PrimaryCovenantAuditStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PrimaryCovenantAudit item = PrimaryCovenantAudits.newPrimaryCovenantAudit("code-998", "label-320");
        try {
            item.moveTo(PrimaryCovenantAuditStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryCovenantAuditStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimaryCovenantAudit item = PrimaryCovenantAudits.newPrimaryCovenantAudit("code-998", "label-320");
        item.setStatus(PrimaryCovenantAuditStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryCovenantAuditStatus.REQUESTED), "move");
    }
}
