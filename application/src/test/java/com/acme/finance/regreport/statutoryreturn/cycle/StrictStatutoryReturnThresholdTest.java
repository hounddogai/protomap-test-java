package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnThresholdTest {
    @Test
    void startsInPlanned() {
        StrictStatutoryReturnThreshold item = StrictStatutoryReturnThresholds.newStrictStatutoryReturnThreshold("code-556", "title-740");
        assertEquals(StrictStatutoryReturnThresholdStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        StrictStatutoryReturnThreshold item = StrictStatutoryReturnThresholds.newStrictStatutoryReturnThreshold("code-556", "title-740");
        try {
            item.moveTo(StrictStatutoryReturnThresholdStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictStatutoryReturnThresholdStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StrictStatutoryReturnThreshold item = StrictStatutoryReturnThresholds.newStrictStatutoryReturnThreshold("code-556", "title-740");
        item.setStatus(StrictStatutoryReturnThresholdStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictStatutoryReturnThresholdStatus.PLANNED), "move");
    }
}
