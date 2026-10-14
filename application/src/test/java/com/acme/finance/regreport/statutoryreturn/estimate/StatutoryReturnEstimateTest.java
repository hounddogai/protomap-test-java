package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnEstimateTest {
    @Test
    void startsInOpen() {
        StatutoryReturnEstimate item = StatutoryReturnEstimates.newStatutoryReturnEstimate("code-333", "name-119");
        assertEquals(StatutoryReturnEstimateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        StatutoryReturnEstimate item = StatutoryReturnEstimates.newStatutoryReturnEstimate("code-333", "name-119");
        try {
            item.moveTo(StatutoryReturnEstimateStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnEstimateStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StatutoryReturnEstimate item = StatutoryReturnEstimates.newStatutoryReturnEstimate("code-333", "name-119");
        item.setStatus(StatutoryReturnEstimateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnEstimateStatus.OPEN), "move");
    }
}
