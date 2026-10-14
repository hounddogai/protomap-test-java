package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingQuotaTest {
    @Test
    void startsInRequested() {
        BillingQuota item = BillingQuotas.newBillingQuota("code-379", "title-198");
        assertEquals(BillingQuotaStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        BillingQuota item = BillingQuotas.newBillingQuota("code-379", "title-198");
        try {
            item.moveTo(BillingQuotaStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingQuotaStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BillingQuota item = BillingQuotas.newBillingQuota("code-379", "title-198");
        item.setStatus(BillingQuotaStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingQuotaStatus.REQUESTED), "move");
    }
}
