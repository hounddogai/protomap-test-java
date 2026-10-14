package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionEntryTest {
    @Test
    void startsInNew() {
        DistributionEntry item = DistributionEntries.newDistributionEntry("code-200", "title-964");
        assertEquals(DistributionEntryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        DistributionEntry item = DistributionEntries.newDistributionEntry("code-200", "title-964");
        try {
            item.moveTo(DistributionEntryStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionEntryStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DistributionEntry item = DistributionEntries.newDistributionEntry("code-200", "title-964");
        item.setStatus(DistributionEntryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionEntryStatus.NEW), "move");
    }
}
