package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalLeaseThresholdTest {
    @Test
    void startsInProposed() {
        SeasonalLeaseThreshold item = SeasonalLeaseThresholds.newSeasonalLeaseThreshold("code-774", "label-954");
        assertEquals(SeasonalLeaseThresholdStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        SeasonalLeaseThreshold item = SeasonalLeaseThresholds.newSeasonalLeaseThreshold("code-774", "label-954");
        try {
            item.moveTo(SeasonalLeaseThresholdStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalLeaseThresholdStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SeasonalLeaseThreshold item = SeasonalLeaseThresholds.newSeasonalLeaseThreshold("code-774", "label-954");
        item.setStatus(SeasonalLeaseThresholdStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalLeaseThresholdStatus.PROPOSED), "move");
    }
}
