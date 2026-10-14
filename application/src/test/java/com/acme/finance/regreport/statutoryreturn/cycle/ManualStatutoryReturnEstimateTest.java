package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualStatutoryReturnEstimateTest {
    @Test
    void startsInIdle() {
        ManualStatutoryReturnEstimate item = ManualStatutoryReturnEstimates.newManualStatutoryReturnEstimate("code-519", "name-481");
        assertEquals(ManualStatutoryReturnEstimateStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        ManualStatutoryReturnEstimate item = ManualStatutoryReturnEstimates.newManualStatutoryReturnEstimate("code-519", "name-481");
        try {
            item.moveTo(ManualStatutoryReturnEstimateStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualStatutoryReturnEstimateStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ManualStatutoryReturnEstimate item = ManualStatutoryReturnEstimates.newManualStatutoryReturnEstimate("code-519", "name-481");
        item.setStatus(ManualStatutoryReturnEstimateStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualStatutoryReturnEstimateStatus.IDLE), "move");
    }
}
