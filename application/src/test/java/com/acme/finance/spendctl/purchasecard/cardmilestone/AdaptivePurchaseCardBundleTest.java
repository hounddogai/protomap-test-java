package com.acme.finance.spendctl.purchasecard.cardmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePurchaseCardBundleTest {
    @Test
    void startsInCreated() {
        AdaptivePurchaseCardBundle item = AdaptivePurchaseCardBundles.newAdaptivePurchaseCardBundle("code-233", "label-707");
        assertEquals(AdaptivePurchaseCardBundleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AdaptivePurchaseCardBundle item = AdaptivePurchaseCardBundles.newAdaptivePurchaseCardBundle("code-233", "label-707");
        try {
            item.moveTo(AdaptivePurchaseCardBundleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptivePurchaseCardBundleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptivePurchaseCardBundle item = AdaptivePurchaseCardBundles.newAdaptivePurchaseCardBundle("code-233", "label-707");
        item.setStatus(AdaptivePurchaseCardBundleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptivePurchaseCardBundleStatus.CREATED), "move");
    }
}
