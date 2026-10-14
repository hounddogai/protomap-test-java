package com.acme.finance.fpna.variance.variancemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackVarianceManifestTest {
    @Test
    void startsInProposed() {
        FallbackVarianceManifest item = FallbackVarianceManifests.newFallbackVarianceManifest("code-440", "title-301");
        assertEquals(FallbackVarianceManifestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FallbackVarianceManifest item = FallbackVarianceManifests.newFallbackVarianceManifest("code-440", "title-301");
        try {
            item.moveTo(FallbackVarianceManifestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackVarianceManifestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackVarianceManifest item = FallbackVarianceManifests.newFallbackVarianceManifest("code-440", "title-301");
        item.setStatus(FallbackVarianceManifestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackVarianceManifestStatus.PROPOSED), "move");
    }
}
