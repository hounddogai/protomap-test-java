package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackDistributionManifestTest {
    @Test
    void startsInProposed() {
        FallbackDistributionManifest item = FallbackDistributionManifests.newFallbackDistributionManifest("code-171", "name-838");
        assertEquals(FallbackDistributionManifestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FallbackDistributionManifest item = FallbackDistributionManifests.newFallbackDistributionManifest("code-171", "name-838");
        try {
            item.moveTo(FallbackDistributionManifestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackDistributionManifestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackDistributionManifest item = FallbackDistributionManifests.newFallbackDistributionManifest("code-171", "name-838");
        item.setStatus(FallbackDistributionManifestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackDistributionManifestStatus.PROPOSED), "move");
    }
}
