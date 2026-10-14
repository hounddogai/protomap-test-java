package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingRatingProfileTest {
    @Test
    void startsInIdle() {
        PendingRatingProfile item = PendingRatingProfiles.newPendingRatingProfile("code-579", "name-766");
        assertEquals(PendingRatingProfileStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PendingRatingProfile item = PendingRatingProfiles.newPendingRatingProfile("code-579", "name-766");
        try {
            item.moveTo(PendingRatingProfileStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingRatingProfileStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PendingRatingProfile item = PendingRatingProfiles.newPendingRatingProfile("code-579", "name-766");
        item.setStatus(PendingRatingProfileStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingRatingProfileStatus.IDLE), "move");
    }
}
