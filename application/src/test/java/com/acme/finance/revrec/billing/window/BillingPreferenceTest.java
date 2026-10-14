package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingPreferenceTest {
    @Test
    void startsInNew() {
        BillingPreference item = BillingPreferences.newBillingPreference("code-661", "label-157");
        assertEquals(BillingPreferenceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        BillingPreference item = BillingPreferences.newBillingPreference("code-661", "label-157");
        try {
            item.moveTo(BillingPreferenceStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingPreferenceStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BillingPreference item = BillingPreferences.newBillingPreference("code-661", "label-157");
        item.setStatus(BillingPreferenceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingPreferenceStatus.NEW), "move");
    }
}
