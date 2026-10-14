package com.acme.finance.investor.distribution.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalDistributionSnapshotTest {
    @Test
    void startsInProposed() {
        SeasonalDistributionSnapshot item = SeasonalDistributionSnapshots.newSeasonalDistributionSnapshot("code-549", "label-571");
        assertEquals(SeasonalDistributionSnapshotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        SeasonalDistributionSnapshot item = SeasonalDistributionSnapshots.newSeasonalDistributionSnapshot("code-549", "label-571");
        try {
            item.moveTo(SeasonalDistributionSnapshotStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalDistributionSnapshotStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SeasonalDistributionSnapshot item = SeasonalDistributionSnapshots.newSeasonalDistributionSnapshot("code-549", "label-571");
        item.setStatus(SeasonalDistributionSnapshotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalDistributionSnapshotStatus.PROPOSED), "move");
    }
}
