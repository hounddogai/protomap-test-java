package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyHeadcountPlanQuotaTest {
    @Test
    void startsInNew() {
        LegacyHeadcountPlanQuota item = LegacyHeadcountPlanQuotas.newLegacyHeadcountPlanQuota("code-864", "name-610");
        assertEquals(LegacyHeadcountPlanQuotaStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        LegacyHeadcountPlanQuota item = LegacyHeadcountPlanQuotas.newLegacyHeadcountPlanQuota("code-864", "name-610");
        try {
            item.moveTo(LegacyHeadcountPlanQuotaStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyHeadcountPlanQuotaStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LegacyHeadcountPlanQuota item = LegacyHeadcountPlanQuotas.newLegacyHeadcountPlanQuota("code-864", "name-610");
        item.setStatus(LegacyHeadcountPlanQuotaStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyHeadcountPlanQuotaStatus.NEW), "move");
    }
}
