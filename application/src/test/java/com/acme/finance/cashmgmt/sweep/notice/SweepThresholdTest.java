package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepThresholdTest {
    @Test
    void startsInCreated() {
        SweepThreshold item = SweepThresholds.newSweepThreshold("code-201", "name-147");
        assertEquals(SweepThresholdStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        SweepThreshold item = SweepThresholds.newSweepThreshold("code-201", "name-147");
        try {
            item.moveTo(SweepThresholdStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepThresholdStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SweepThreshold item = SweepThresholds.newSweepThreshold("code-201", "name-147");
        item.setStatus(SweepThresholdStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepThresholdStatus.CREATED), "move");
    }
}
