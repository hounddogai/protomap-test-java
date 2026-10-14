package com.acme.finance.revrec.deferral.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictDeferralAuditTest {
    @Test
    void startsInProposed() {
        StrictDeferralAudit item = StrictDeferralAudits.newStrictDeferralAudit("code-614", "label-496");
        assertEquals(StrictDeferralAuditStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        StrictDeferralAudit item = StrictDeferralAudits.newStrictDeferralAudit("code-614", "label-496");
        try {
            item.moveTo(StrictDeferralAuditStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictDeferralAuditStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StrictDeferralAudit item = StrictDeferralAudits.newStrictDeferralAudit("code-614", "label-496");
        item.setStatus(StrictDeferralAuditStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictDeferralAuditStatus.PROPOSED), "move");
    }
}
