package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledStatutoryReturnEstimateTest {
    @Test
    void startsInPlanned() {
        ScheduledStatutoryReturnEstimate item = ScheduledStatutoryReturnEstimates.newScheduledStatutoryReturnEstimate("code-134", "title-994");
        assertEquals(ScheduledStatutoryReturnEstimateStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        ScheduledStatutoryReturnEstimate item = ScheduledStatutoryReturnEstimates.newScheduledStatutoryReturnEstimate("code-134", "title-994");
        try {
            item.moveTo(ScheduledStatutoryReturnEstimateStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledStatutoryReturnEstimateStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduledStatutoryReturnEstimate item = ScheduledStatutoryReturnEstimates.newScheduledStatutoryReturnEstimate("code-134", "title-994");
        item.setStatus(ScheduledStatutoryReturnEstimateStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledStatutoryReturnEstimateStatus.PLANNED), "move");
    }
}
