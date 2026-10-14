package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultPurchaseCardPreferenceTest {
    @Test
    void startsInPlanned() {
        DefaultPurchaseCardPreference item = DefaultPurchaseCardPreferences.newDefaultPurchaseCardPreference("code-261", "label-974");
        assertEquals(DefaultPurchaseCardPreferenceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        DefaultPurchaseCardPreference item = DefaultPurchaseCardPreferences.newDefaultPurchaseCardPreference("code-261", "label-974");
        try {
            item.moveTo(DefaultPurchaseCardPreferenceStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultPurchaseCardPreferenceStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DefaultPurchaseCardPreference item = DefaultPurchaseCardPreferences.newDefaultPurchaseCardPreference("code-261", "label-974");
        item.setStatus(DefaultPurchaseCardPreferenceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultPurchaseCardPreferenceStatus.PLANNED), "move");
    }
}
