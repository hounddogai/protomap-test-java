package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualStatutoryReturnScoreTest {
    @Test
    void startsInRequested() {
        ManualStatutoryReturnScore item = ManualStatutoryReturnScores.newManualStatutoryReturnScore("code-247", "label-209");
        assertEquals(ManualStatutoryReturnScoreStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ManualStatutoryReturnScore item = ManualStatutoryReturnScores.newManualStatutoryReturnScore("code-247", "label-209");
        try {
            item.moveTo(ManualStatutoryReturnScoreStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualStatutoryReturnScoreStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ManualStatutoryReturnScore item = ManualStatutoryReturnScores.newManualStatutoryReturnScore("code-247", "label-209");
        item.setStatus(ManualStatutoryReturnScoreStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualStatutoryReturnScoreStatus.REQUESTED), "move");
    }
}
