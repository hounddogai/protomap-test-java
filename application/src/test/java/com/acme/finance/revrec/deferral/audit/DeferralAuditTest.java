package com.acme.finance.revrec.deferral.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralAuditTest {
    @Test
    void startsInNew() {
        DeferralAudit item = DeferralAudits.newDeferralAudit("code-556", "title-311");
        assertEquals(DeferralAuditStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        DeferralAudit item = DeferralAudits.newDeferralAudit("code-556", "title-311");
        try {
            item.moveTo(DeferralAuditStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralAuditStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DeferralAudit item = DeferralAudits.newDeferralAudit("code-556", "title-311");
        item.setStatus(DeferralAuditStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralAuditStatus.NEW), "move");
    }
}
