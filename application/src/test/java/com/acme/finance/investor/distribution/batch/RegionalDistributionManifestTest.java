package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalDistributionManifestTest {
    @Test
    void startsInIdle() {
        RegionalDistributionManifest item = RegionalDistributionManifests.newRegionalDistributionManifest("code-964", "title-934");
        assertEquals(RegionalDistributionManifestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        RegionalDistributionManifest item = RegionalDistributionManifests.newRegionalDistributionManifest("code-964", "title-934");
        try {
            item.moveTo(RegionalDistributionManifestStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalDistributionManifestStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RegionalDistributionManifest item = RegionalDistributionManifests.newRegionalDistributionManifest("code-964", "title-934");
        item.setStatus(RegionalDistributionManifestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalDistributionManifestStatus.IDLE), "move");
    }
}
