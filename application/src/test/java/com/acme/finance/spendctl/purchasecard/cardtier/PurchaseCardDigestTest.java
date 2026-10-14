package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardDigestTest {
    @Test
    void startsInCreated() {
        PurchaseCardDigest item = PurchaseCardDigests.newPurchaseCardDigest("code-892", "name-168");
        assertEquals(PurchaseCardDigestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PurchaseCardDigest item = PurchaseCardDigests.newPurchaseCardDigest("code-892", "name-168");
        try {
            item.moveTo(PurchaseCardDigestStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardDigestStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PurchaseCardDigest item = PurchaseCardDigests.newPurchaseCardDigest("code-892", "name-168");
        item.setStatus(PurchaseCardDigestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardDigestStatus.CREATED), "move");
    }
}
