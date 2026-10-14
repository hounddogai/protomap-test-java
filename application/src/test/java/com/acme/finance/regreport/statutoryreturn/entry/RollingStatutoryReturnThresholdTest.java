package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingStatutoryReturnThresholdTest {
    @Test
    void startsInIdle() {
        RollingStatutoryReturnThreshold item = RollingStatutoryReturnThresholds.newRollingStatutoryReturnThreshold("code-948", "name-864");
        assertEquals(RollingStatutoryReturnThresholdStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RollingStatutoryReturnThreshold item = RollingStatutoryReturnThresholds.newRollingStatutoryReturnThreshold("code-948", "name-864");
        try {
            item.moveTo(RollingStatutoryReturnThresholdStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingStatutoryReturnThresholdStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RollingStatutoryReturnThreshold item = RollingStatutoryReturnThresholds.newRollingStatutoryReturnThreshold("code-948", "name-864");
        item.setStatus(RollingStatutoryReturnThresholdStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingStatutoryReturnThresholdStatus.IDLE), "move");
    }
}
