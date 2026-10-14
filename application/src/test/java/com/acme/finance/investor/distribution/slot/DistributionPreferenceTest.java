package com.acme.finance.investor.distribution.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionPreferenceTest {
    @Test
    void startsInProposed() {
        DistributionPreference item = DistributionPreferences.newDistributionPreference("code-983", "label-175");
        assertEquals(DistributionPreferenceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        DistributionPreference item = DistributionPreferences.newDistributionPreference("code-983", "label-175");
        try {
            item.moveTo(DistributionPreferenceStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionPreferenceStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DistributionPreference item = DistributionPreferences.newDistributionPreference("code-983", "label-175");
        item.setStatus(DistributionPreferenceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionPreferenceStatus.PROPOSED), "move");
    }
}
