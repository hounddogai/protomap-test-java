package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralPreferenceTest {
    @Test
    void startsInPlanned() {
        DeferralPreference item = DeferralPreferences.newDeferralPreference("code-914", "label-387");
        assertEquals(DeferralPreferenceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DeferralPreference item = DeferralPreferences.newDeferralPreference("code-914", "label-387");
        try {
            item.moveTo(DeferralPreferenceStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralPreferenceStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DeferralPreference item = DeferralPreferences.newDeferralPreference("code-914", "label-387");
        item.setStatus(DeferralPreferenceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralPreferenceStatus.PLANNED), "move");
    }
}
