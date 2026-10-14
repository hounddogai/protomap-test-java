package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedScheduleQuotaTest {
    @Test
    void startsInProposed() {
        CappedScheduleQuota item = CappedScheduleQuotas.newCappedScheduleQuota("code-73", "title-230");
        assertEquals(CappedScheduleQuotaStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CappedScheduleQuota item = CappedScheduleQuotas.newCappedScheduleQuota("code-73", "title-230");
        try {
            item.moveTo(CappedScheduleQuotaStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedScheduleQuotaStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CappedScheduleQuota item = CappedScheduleQuotas.newCappedScheduleQuota("code-73", "title-230");
        item.setStatus(CappedScheduleQuotaStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedScheduleQuotaStatus.PROPOSED), "move");
    }
}
