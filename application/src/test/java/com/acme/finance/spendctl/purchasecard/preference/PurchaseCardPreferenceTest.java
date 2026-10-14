package com.acme.finance.spendctl.purchasecard.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardPreferenceTest {
    @Test
    void startsInPlanned() {
        PurchaseCardPreference item = PurchaseCardPreferences.newPurchaseCardPreference("code-603", "title-484");
        assertEquals(PurchaseCardPreferenceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        PurchaseCardPreference item = PurchaseCardPreferences.newPurchaseCardPreference("code-603", "title-484");
        try {
            item.moveTo(PurchaseCardPreferenceStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardPreferenceStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PurchaseCardPreference item = PurchaseCardPreferences.newPurchaseCardPreference("code-603", "title-484");
        item.setStatus(PurchaseCardPreferenceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardPreferenceStatus.PLANNED), "move");
    }
}
