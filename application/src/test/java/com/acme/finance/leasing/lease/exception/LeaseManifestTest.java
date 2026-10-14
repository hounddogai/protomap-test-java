package com.acme.finance.leasing.lease.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseManifestTest {
    @Test
    void startsInOpen() {
        LeaseManifest item = LeaseManifests.newLeaseManifest("code-262", "name-92");
        assertEquals(LeaseManifestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        LeaseManifest item = LeaseManifests.newLeaseManifest("code-262", "name-92");
        try {
            item.moveTo(LeaseManifestStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseManifestStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LeaseManifest item = LeaseManifests.newLeaseManifest("code-262", "name-92");
        item.setStatus(LeaseManifestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseManifestStatus.OPEN), "move");
    }
}
