package com.acme.finance.cashmgmt.sweep.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepQuotaTest {
    @Test
    void startsInNew() {
        SweepQuota item = SweepQuotas.newSweepQuota("code-178", "label-683");
        assertEquals(SweepQuotaStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        SweepQuota item = SweepQuotas.newSweepQuota("code-178", "label-683");
        try {
            item.moveTo(SweepQuotaStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepQuotaStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        SweepQuota item = SweepQuotas.newSweepQuota("code-178", "label-683");
        item.setStatus(SweepQuotaStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepQuotaStatus.NEW), "move");
    }
}
