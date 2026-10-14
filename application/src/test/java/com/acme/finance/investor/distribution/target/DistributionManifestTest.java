package com.acme.finance.investor.distribution.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionManifestTest {
    @Test
    void startsInCreated() {
        DistributionManifest item = DistributionManifests.newDistributionManifest("code-136", "title-957");
        assertEquals(DistributionManifestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        DistributionManifest item = DistributionManifests.newDistributionManifest("code-136", "title-957");
        try {
            item.moveTo(DistributionManifestStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionManifestStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DistributionManifest item = DistributionManifests.newDistributionManifest("code-136", "title-957");
        item.setStatus(DistributionManifestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionManifestStatus.CREATED), "move");
    }
}
