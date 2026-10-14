package com.acme.finance.leasing.lease.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLeaseQuotaTest {
    @Test
    void startsInNew() {
        ManualLeaseQuota item = ManualLeaseQuotas.newManualLeaseQuota("code-190", "title-452");
        assertEquals(ManualLeaseQuotaStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ManualLeaseQuota item = ManualLeaseQuotas.newManualLeaseQuota("code-190", "title-452");
        try {
            item.moveTo(ManualLeaseQuotaStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualLeaseQuotaStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ManualLeaseQuota item = ManualLeaseQuotas.newManualLeaseQuota("code-190", "title-452");
        item.setStatus(ManualLeaseQuotaStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualLeaseQuotaStatus.NEW), "move");
    }
}
