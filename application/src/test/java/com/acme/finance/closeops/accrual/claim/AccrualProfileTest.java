package com.acme.finance.closeops.accrual.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualProfileTest {
    @Test
    void startsInPlanned() {
        AccrualProfile item = AccrualProfiles.newAccrualProfile("code-333", "name-995");
        assertEquals(AccrualProfileStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        AccrualProfile item = AccrualProfiles.newAccrualProfile("code-333", "name-995");
        try {
            item.moveTo(AccrualProfileStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualProfileStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AccrualProfile item = AccrualProfiles.newAccrualProfile("code-333", "name-995");
        item.setStatus(AccrualProfileStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualProfileStatus.PLANNED), "move");
    }
}
