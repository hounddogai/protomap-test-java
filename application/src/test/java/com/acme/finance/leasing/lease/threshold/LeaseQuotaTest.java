package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseQuotaTest {
    @Test
    void startsInDraft() {
        LeaseQuota item = LeaseQuotas.newLeaseQuota("code-572", "label-160");
        assertEquals(LeaseQuotaStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        LeaseQuota item = LeaseQuotas.newLeaseQuota("code-572", "label-160");
        try {
            item.moveTo(LeaseQuotaStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseQuotaStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LeaseQuota item = LeaseQuotas.newLeaseQuota("code-572", "label-160");
        item.setStatus(LeaseQuotaStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseQuotaStatus.DRAFT), "move");
    }
}
