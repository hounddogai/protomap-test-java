package com.acme.finance.cashmgmt.cashposition.positionquota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCashPositionQuotaTest {
    @Test
    void startsInOpen() {
        FallbackCashPositionQuota item = FallbackCashPositionQuotas.newFallbackCashPositionQuota("code-333", "label-532");
        assertEquals(FallbackCashPositionQuotaStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        FallbackCashPositionQuota item = FallbackCashPositionQuotas.newFallbackCashPositionQuota("code-333", "label-532");
        try {
            item.moveTo(FallbackCashPositionQuotaStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackCashPositionQuotaStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FallbackCashPositionQuota item = FallbackCashPositionQuotas.newFallbackCashPositionQuota("code-333", "label-532");
        item.setStatus(FallbackCashPositionQuotaStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackCashPositionQuotaStatus.OPEN), "move");
    }
}
