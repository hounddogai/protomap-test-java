package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalProfileTest {
    @Test
    void startsInIdle() {
        RenewalProfile item = RenewalProfiles.newRenewalProfile("code-332", "title-299");
        assertEquals(RenewalProfileStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RenewalProfile item = RenewalProfiles.newRenewalProfile("code-332", "title-299");
        try {
            item.moveTo(RenewalProfileStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalProfileStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RenewalProfile item = RenewalProfiles.newRenewalProfile("code-332", "title-299");
        item.setStatus(RenewalProfileStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalProfileStatus.IDLE), "move");
    }
}
