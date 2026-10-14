package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnDigestTest {
    @Test
    void startsInRequested() {
        StatutoryReturnDigest item = StatutoryReturnDigests.newStatutoryReturnDigest("code-568", "label-537");
        assertEquals(StatutoryReturnDigestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        StatutoryReturnDigest item = StatutoryReturnDigests.newStatutoryReturnDigest("code-568", "label-537");
        try {
            item.moveTo(StatutoryReturnDigestStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnDigestStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StatutoryReturnDigest item = StatutoryReturnDigests.newStatutoryReturnDigest("code-568", "label-537");
        item.setStatus(StatutoryReturnDigestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnDigestStatus.REQUESTED), "move");
    }
}
