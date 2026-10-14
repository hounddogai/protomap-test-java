package com.acme.finance.spendctl.purchasecard.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardQuotaTest {
    @Test
    void startsInPlanned() {
        PurchaseCardQuota item = PurchaseCardQuotas.newPurchaseCardQuota("code-780", "label-535");
        assertEquals(PurchaseCardQuotaStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        PurchaseCardQuota item = PurchaseCardQuotas.newPurchaseCardQuota("code-780", "label-535");
        try {
            item.moveTo(PurchaseCardQuotaStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardQuotaStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PurchaseCardQuota item = PurchaseCardQuotas.newPurchaseCardQuota("code-780", "label-535");
        item.setStatus(PurchaseCardQuotaStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardQuotaStatus.PLANNED), "move");
    }
}
