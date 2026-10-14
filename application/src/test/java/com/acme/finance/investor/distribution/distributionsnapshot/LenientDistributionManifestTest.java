package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientDistributionManifestTest {
    @Test
    void startsInRequested() {
        LenientDistributionManifest item = LenientDistributionManifests.newLenientDistributionManifest("code-689", "title-617");
        assertEquals(LenientDistributionManifestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LenientDistributionManifest item = LenientDistributionManifests.newLenientDistributionManifest("code-689", "title-617");
        try {
            item.moveTo(LenientDistributionManifestStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientDistributionManifestStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LenientDistributionManifest item = LenientDistributionManifests.newLenientDistributionManifest("code-689", "title-617");
        item.setStatus(LenientDistributionManifestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientDistributionManifestStatus.REQUESTED), "move");
    }
}
