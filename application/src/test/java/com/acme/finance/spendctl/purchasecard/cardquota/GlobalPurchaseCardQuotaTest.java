package com.acme.finance.spendctl.purchasecard.cardquota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPurchaseCardQuotaTest {
    @Test
    void startsInNew() {
        GlobalPurchaseCardQuota item = GlobalPurchaseCardQuotas.newGlobalPurchaseCardQuota("code-717", "name-384");
        assertEquals(GlobalPurchaseCardQuotaStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        GlobalPurchaseCardQuota item = GlobalPurchaseCardQuotas.newGlobalPurchaseCardQuota("code-717", "name-384");
        try {
            item.moveTo(GlobalPurchaseCardQuotaStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalPurchaseCardQuotaStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        GlobalPurchaseCardQuota item = GlobalPurchaseCardQuotas.newGlobalPurchaseCardQuota("code-717", "name-384");
        item.setStatus(GlobalPurchaseCardQuotaStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalPurchaseCardQuotaStatus.NEW), "move");
    }
}
