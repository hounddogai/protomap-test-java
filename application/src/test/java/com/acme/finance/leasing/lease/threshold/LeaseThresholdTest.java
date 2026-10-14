package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseThresholdTest {
    @Test
    void startsInRequested() {
        LeaseThreshold item = LeaseThresholds.newLeaseThreshold("code-973", "title-60");
        assertEquals(LeaseThresholdStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LeaseThreshold item = LeaseThresholds.newLeaseThreshold("code-973", "title-60");
        try {
            item.moveTo(LeaseThresholdStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseThresholdStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LeaseThreshold item = LeaseThresholds.newLeaseThreshold("code-973", "title-60");
        item.setStatus(LeaseThresholdStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseThresholdStatus.REQUESTED), "move");
    }
}
