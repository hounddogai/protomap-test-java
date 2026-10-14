package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeasePreferenceTest {
    @Test
    void startsInCreated() {
        LeasePreference item = LeasePreferences.newLeasePreference("code-14", "label-967");
        assertEquals(LeasePreferenceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LeasePreference item = LeasePreferences.newLeasePreference("code-14", "label-967");
        try {
            item.moveTo(LeasePreferenceStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeasePreferenceStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LeasePreference item = LeasePreferences.newLeasePreference("code-14", "label-967");
        item.setStatus(LeasePreferenceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeasePreferenceStatus.CREATED), "move");
    }
}
