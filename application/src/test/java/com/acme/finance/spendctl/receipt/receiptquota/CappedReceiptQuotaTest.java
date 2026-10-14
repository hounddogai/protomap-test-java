package com.acme.finance.spendctl.receipt.receiptquota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedReceiptQuotaTest {
    @Test
    void startsInProposed() {
        CappedReceiptQuota item = CappedReceiptQuotas.newCappedReceiptQuota("code-342", "name-758");
        assertEquals(CappedReceiptQuotaStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CappedReceiptQuota item = CappedReceiptQuotas.newCappedReceiptQuota("code-342", "name-758");
        try {
            item.moveTo(CappedReceiptQuotaStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedReceiptQuotaStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CappedReceiptQuota item = CappedReceiptQuotas.newCappedReceiptQuota("code-342", "name-758");
        item.setStatus(CappedReceiptQuotaStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedReceiptQuotaStatus.PROPOSED), "move");
    }
}
