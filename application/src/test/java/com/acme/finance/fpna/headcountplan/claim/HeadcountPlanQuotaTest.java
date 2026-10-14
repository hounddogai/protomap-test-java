package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanQuotaTest {
    @Test
    void startsInNew() {
        HeadcountPlanQuota item = HeadcountPlanQuotas.newHeadcountPlanQuota("code-774", "title-742");
        assertEquals(HeadcountPlanQuotaStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        HeadcountPlanQuota item = HeadcountPlanQuotas.newHeadcountPlanQuota("code-774", "title-742");
        try {
            item.moveTo(HeadcountPlanQuotaStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanQuotaStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        HeadcountPlanQuota item = HeadcountPlanQuotas.newHeadcountPlanQuota("code-774", "title-742");
        item.setStatus(HeadcountPlanQuotaStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanQuotaStatus.NEW), "move");
    }
}
