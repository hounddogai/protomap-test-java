package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnThresholdTest {
    @Test
    void startsInProposed() {
        StatutoryReturnThreshold item = StatutoryReturnThresholds.newStatutoryReturnThreshold("code-327", "title-991");
        assertEquals(StatutoryReturnThresholdStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        StatutoryReturnThreshold item = StatutoryReturnThresholds.newStatutoryReturnThreshold("code-327", "title-991");
        try {
            item.moveTo(StatutoryReturnThresholdStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnThresholdStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StatutoryReturnThreshold item = StatutoryReturnThresholds.newStatutoryReturnThreshold("code-327", "title-991");
        item.setStatus(StatutoryReturnThresholdStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnThresholdStatus.PROPOSED), "move");
    }
}
