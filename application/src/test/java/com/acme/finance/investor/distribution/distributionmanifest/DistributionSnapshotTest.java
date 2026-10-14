package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionSnapshotTest {
    @Test
    void startsInCreated() {
        DistributionSnapshot item = DistributionSnapshots.newDistributionSnapshot("code-405", "title-571");
        assertEquals(DistributionSnapshotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        DistributionSnapshot item = DistributionSnapshots.newDistributionSnapshot("code-405", "title-571");
        try {
            item.moveTo(DistributionSnapshotStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionSnapshotStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DistributionSnapshot item = DistributionSnapshots.newDistributionSnapshot("code-405", "title-571");
        item.setStatus(DistributionSnapshotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionSnapshotStatus.CREATED), "move");
    }
}
