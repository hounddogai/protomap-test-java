package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationQuotaTest {
    @Test
    void startsInProposed() {
        ReconciliationQuota item = ReconciliationQuotas.newReconciliationQuota("code-848", "label-530");
        assertEquals(ReconciliationQuotaStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ReconciliationQuota item = ReconciliationQuotas.newReconciliationQuota("code-848", "label-530");
        try {
            item.moveTo(ReconciliationQuotaStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationQuotaStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ReconciliationQuota item = ReconciliationQuotas.newReconciliationQuota("code-848", "label-530");
        item.setStatus(ReconciliationQuotaStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationQuotaStatus.PROPOSED), "move");
    }
}
