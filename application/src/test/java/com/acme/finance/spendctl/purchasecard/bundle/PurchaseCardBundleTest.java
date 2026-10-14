package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardBundleTest {
    @Test
    void startsInOpen() {
        PurchaseCardBundle item = PurchaseCardBundles.newPurchaseCardBundle("code-635", "title-238");
        assertEquals(PurchaseCardBundleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PurchaseCardBundle item = PurchaseCardBundles.newPurchaseCardBundle("code-635", "title-238");
        try {
            item.moveTo(PurchaseCardBundleStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardBundleStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PurchaseCardBundle item = PurchaseCardBundles.newPurchaseCardBundle("code-635", "title-238");
        item.setStatus(PurchaseCardBundleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardBundleStatus.OPEN), "move");
    }
}
