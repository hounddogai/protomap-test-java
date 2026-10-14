package com.acme.finance.taxops.provision.provisionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictProvisionThresholdTest {
    @Test
    void startsInRequested() {
        StrictProvisionThreshold item = StrictProvisionThresholds.newStrictProvisionThreshold("code-398", "name-725");
        assertEquals(StrictProvisionThresholdStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        StrictProvisionThreshold item = StrictProvisionThresholds.newStrictProvisionThreshold("code-398", "name-725");
        try {
            item.moveTo(StrictProvisionThresholdStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictProvisionThresholdStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StrictProvisionThreshold item = StrictProvisionThresholds.newStrictProvisionThreshold("code-398", "name-725");
        item.setStatus(StrictProvisionThresholdStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictProvisionThresholdStatus.REQUESTED), "move");
    }
}
