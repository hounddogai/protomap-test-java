package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardClaimTest {
    @Test
    void startsInOpen() {
        PurchaseCardClaim item = PurchaseCardClaims.newPurchaseCardClaim("code-987", "title-776");
        assertEquals(PurchaseCardClaimStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PurchaseCardClaim item = PurchaseCardClaims.newPurchaseCardClaim("code-987", "title-776");
        try {
            item.moveTo(PurchaseCardClaimStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardClaimStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PurchaseCardClaim item = PurchaseCardClaims.newPurchaseCardClaim("code-987", "title-776");
        item.setStatus(PurchaseCardClaimStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardClaimStatus.OPEN), "move");
    }
}
