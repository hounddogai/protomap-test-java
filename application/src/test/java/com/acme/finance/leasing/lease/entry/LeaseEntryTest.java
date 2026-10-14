package com.acme.finance.leasing.lease.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseEntryTest {
    @Test
    void startsInNew() {
        LeaseEntry item = LeaseEntries.newLeaseEntry("code-231", "title-891");
        assertEquals(LeaseEntryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        LeaseEntry item = LeaseEntries.newLeaseEntry("code-231", "title-891");
        try {
            item.moveTo(LeaseEntryStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseEntryStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LeaseEntry item = LeaseEntries.newLeaseEntry("code-231", "title-891");
        item.setStatus(LeaseEntryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseEntryStatus.NEW), "move");
    }
}
