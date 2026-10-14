package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCashPositionQuotaTest {
    @Test
    void startsInPlanned() {
        LegacyCashPositionQuota item = LegacyCashPositionQuotas.newLegacyCashPositionQuota("code-600", "name-798");
        assertEquals(LegacyCashPositionQuotaStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        LegacyCashPositionQuota item = LegacyCashPositionQuotas.newLegacyCashPositionQuota("code-600", "name-798");
        try {
            item.moveTo(LegacyCashPositionQuotaStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyCashPositionQuotaStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LegacyCashPositionQuota item = LegacyCashPositionQuotas.newLegacyCashPositionQuota("code-600", "name-798");
        item.setStatus(LegacyCashPositionQuotaStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyCashPositionQuotaStatus.PLANNED), "move");
    }
}
