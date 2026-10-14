package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseMappingTest {
    @Test
    void startsInNew() {
        LeaseMapping item = LeaseMappings.newLeaseMapping("code-964", "name-485");
        assertEquals(LeaseMappingStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        LeaseMapping item = LeaseMappings.newLeaseMapping("code-964", "name-485");
        try {
            item.moveTo(LeaseMappingStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseMappingStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LeaseMapping item = LeaseMappings.newLeaseMapping("code-964", "name-485");
        item.setStatus(LeaseMappingStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseMappingStatus.NEW), "move");
    }
}
