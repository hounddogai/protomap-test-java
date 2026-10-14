package com.acme.finance.leasing.renewal.renewaldraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalPreferenceTest {
    @Test
    void startsInProposed() {
        RenewalPreference item = RenewalPreferences.newRenewalPreference("code-593", "name-603");
        assertEquals(RenewalPreferenceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        RenewalPreference item = RenewalPreferences.newRenewalPreference("code-593", "name-603");
        try {
            item.moveTo(RenewalPreferenceStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalPreferenceStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RenewalPreference item = RenewalPreferences.newRenewalPreference("code-593", "name-603");
        item.setStatus(RenewalPreferenceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalPreferenceStatus.PROPOSED), "move");
    }
}
