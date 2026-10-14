package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardBundleTest {
    @Test
    void startsInCreated() {
        ScheduledPurchaseCardBundle item = ScheduledPurchaseCardBundles.newScheduledPurchaseCardBundle("code-374", "name-9");
        assertEquals(ScheduledPurchaseCardBundleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        ScheduledPurchaseCardBundle item = ScheduledPurchaseCardBundles.newScheduledPurchaseCardBundle("code-374", "name-9");
        try {
            item.moveTo(ScheduledPurchaseCardBundleStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledPurchaseCardBundleStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduledPurchaseCardBundle item = ScheduledPurchaseCardBundles.newScheduledPurchaseCardBundle("code-374", "name-9");
        item.setStatus(ScheduledPurchaseCardBundleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledPurchaseCardBundleStatus.CREATED), "move");
    }
}
