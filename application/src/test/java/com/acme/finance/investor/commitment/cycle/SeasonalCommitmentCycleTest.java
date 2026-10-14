package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentCycleTest {
    @Test
    void startsInNew() {
        SeasonalCommitmentCycle item = SeasonalCommitmentCycles.newSeasonalCommitmentCycle("code-392", "label-429");
        assertEquals(SeasonalCommitmentCycleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        SeasonalCommitmentCycle item = SeasonalCommitmentCycles.newSeasonalCommitmentCycle("code-392", "label-429");
        try {
            item.moveTo(SeasonalCommitmentCycleStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalCommitmentCycleStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        SeasonalCommitmentCycle item = SeasonalCommitmentCycles.newSeasonalCommitmentCycle("code-392", "label-429");
        item.setStatus(SeasonalCommitmentCycleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalCommitmentCycleStatus.NEW), "move");
    }
}
