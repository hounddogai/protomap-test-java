package com.acme.finance.investor.commitment.commitmenttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentThresholdTest {
    @Test
    void startsInIdle() {
        SeasonalCommitmentThreshold item = SeasonalCommitmentThresholds.newSeasonalCommitmentThreshold("code-246", "title-358");
        assertEquals(SeasonalCommitmentThresholdStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        SeasonalCommitmentThreshold item = SeasonalCommitmentThresholds.newSeasonalCommitmentThreshold("code-246", "title-358");
        try {
            item.moveTo(SeasonalCommitmentThresholdStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalCommitmentThresholdStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SeasonalCommitmentThreshold item = SeasonalCommitmentThresholds.newSeasonalCommitmentThreshold("code-246", "title-358");
        item.setStatus(SeasonalCommitmentThresholdStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalCommitmentThresholdStatus.IDLE), "move");
    }
}
