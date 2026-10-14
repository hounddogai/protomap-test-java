package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackReceiptQuotaTest {
    @Test
    void startsInDraft() {
        FallbackReceiptQuota item = FallbackReceiptQuotas.newFallbackReceiptQuota("code-81", "name-19");
        assertEquals(FallbackReceiptQuotaStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        FallbackReceiptQuota item = FallbackReceiptQuotas.newFallbackReceiptQuota("code-81", "name-19");
        try {
            item.moveTo(FallbackReceiptQuotaStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackReceiptQuotaStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FallbackReceiptQuota item = FallbackReceiptQuotas.newFallbackReceiptQuota("code-81", "name-19");
        item.setStatus(FallbackReceiptQuotaStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackReceiptQuotaStatus.DRAFT), "move");
    }
}
