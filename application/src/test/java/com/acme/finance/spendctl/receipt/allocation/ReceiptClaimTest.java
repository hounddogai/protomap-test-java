package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptClaimTest {
    @Test
    void startsInProposed() {
        ReceiptClaim item = ReceiptClaims.newReceiptClaim("code-530", "title-399");
        assertEquals(ReceiptClaimStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ReceiptClaim item = ReceiptClaims.newReceiptClaim("code-530", "title-399");
        try {
            item.moveTo(ReceiptClaimStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptClaimStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ReceiptClaim item = ReceiptClaims.newReceiptClaim("code-530", "title-399");
        item.setStatus(ReceiptClaimStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptClaimStatus.PROPOSED), "move");
    }
}
