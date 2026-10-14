package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnProfileTest {
    @Test
    void startsInRequested() {
        StatutoryReturnProfile item = StatutoryReturnProfiles.newStatutoryReturnProfile("code-917", "name-204");
        assertEquals(StatutoryReturnProfileStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        StatutoryReturnProfile item = StatutoryReturnProfiles.newStatutoryReturnProfile("code-917", "name-204");
        try {
            item.moveTo(StatutoryReturnProfileStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnProfileStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StatutoryReturnProfile item = StatutoryReturnProfiles.newStatutoryReturnProfile("code-917", "name-204");
        item.setStatus(StatutoryReturnProfileStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnProfileStatus.REQUESTED), "move");
    }
}
