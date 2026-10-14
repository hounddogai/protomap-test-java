package com.acme.finance.closeops.accrual.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualQuotaTest {
    @Test
    void startsInProposed() {
        AccrualQuota item = AccrualQuotas.newAccrualQuota("code-223", "label-671");
        assertEquals(AccrualQuotaStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        AccrualQuota item = AccrualQuotas.newAccrualQuota("code-223", "label-671");
        try {
            item.moveTo(AccrualQuotaStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualQuotaStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AccrualQuota item = AccrualQuotas.newAccrualQuota("code-223", "label-671");
        item.setStatus(AccrualQuotaStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualQuotaStatus.PROPOSED), "move");
    }
}
