package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyReconciliationAuditTest {
    @Test
    void startsInProposed() {
        LegacyReconciliationAudit item = LegacyReconciliationAudits.newLegacyReconciliationAudit("code-188", "title-822");
        assertEquals(LegacyReconciliationAuditStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LegacyReconciliationAudit item = LegacyReconciliationAudits.newLegacyReconciliationAudit("code-188", "title-822");
        try {
            item.moveTo(LegacyReconciliationAuditStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyReconciliationAuditStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LegacyReconciliationAudit item = LegacyReconciliationAudits.newLegacyReconciliationAudit("code-188", "title-822");
        item.setStatus(LegacyReconciliationAuditStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyReconciliationAuditStatus.PROPOSED), "move");
    }
}
