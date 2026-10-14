package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledNavQuotaTest {
    @Test
    void startsInPlanned() {
        ScheduledNavQuota item = ScheduledNavQuotas.newScheduledNavQuota("code-430", "name-90");
        assertEquals(ScheduledNavQuotaStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        ScheduledNavQuota item = ScheduledNavQuotas.newScheduledNavQuota("code-430", "name-90");
        try {
            item.moveTo(ScheduledNavQuotaStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledNavQuotaStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduledNavQuota item = ScheduledNavQuotas.newScheduledNavQuota("code-430", "name-90");
        item.setStatus(ScheduledNavQuotaStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledNavQuotaStatus.PLANNED), "move");
    }
}
