package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLeaseBaselineTest {
    @Test
    void startsInNew() {
        ManualLeaseBaseline item = ManualLeaseBaselines.newManualLeaseBaseline("code-38", "name-318");
        assertEquals(ManualLeaseBaselineStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ManualLeaseBaseline item = ManualLeaseBaselines.newManualLeaseBaseline("code-38", "name-318");
        try {
            item.moveTo(ManualLeaseBaselineStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualLeaseBaselineStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ManualLeaseBaseline item = ManualLeaseBaselines.newManualLeaseBaseline("code-38", "name-318");
        item.setStatus(ManualLeaseBaselineStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualLeaseBaselineStatus.NEW), "move");
    }
}
