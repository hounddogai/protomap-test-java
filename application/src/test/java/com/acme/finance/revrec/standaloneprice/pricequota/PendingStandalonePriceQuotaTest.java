package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingStandalonePriceQuotaTest {
    @Test
    void startsInRequested() {
        PendingStandalonePriceQuota item = PendingStandalonePriceQuotas.newPendingStandalonePriceQuota("code-419", "label-990");
        assertEquals(PendingStandalonePriceQuotaStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PendingStandalonePriceQuota item = PendingStandalonePriceQuotas.newPendingStandalonePriceQuota("code-419", "label-990");
        try {
            item.moveTo(PendingStandalonePriceQuotaStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingStandalonePriceQuotaStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingStandalonePriceQuota item = PendingStandalonePriceQuotas.newPendingStandalonePriceQuota("code-419", "label-990");
        item.setStatus(PendingStandalonePriceQuotaStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingStandalonePriceQuotaStatus.REQUESTED), "move");
    }
}
