package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleQuotaTest {
    @Test
    void startsInIdle() {
        ScheduleQuota item = ScheduleQuotas.newScheduleQuota("code-221", "title-663");
        assertEquals(ScheduleQuotaStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ScheduleQuota item = ScheduleQuotas.newScheduleQuota("code-221", "title-663");
        try {
            item.moveTo(ScheduleQuotaStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleQuotaStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScheduleQuota item = ScheduleQuotas.newScheduleQuota("code-221", "title-663");
        item.setStatus(ScheduleQuotaStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleQuotaStatus.IDLE), "move");
    }
}
