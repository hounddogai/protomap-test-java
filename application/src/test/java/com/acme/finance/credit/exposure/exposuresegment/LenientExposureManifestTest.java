package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientExposureManifestTest {
    @Test
    void startsInCreated() {
        LenientExposureManifest item = LenientExposureManifests.newLenientExposureManifest("code-175", "name-980");
        assertEquals(LenientExposureManifestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LenientExposureManifest item = LenientExposureManifests.newLenientExposureManifest("code-175", "name-980");
        try {
            item.moveTo(LenientExposureManifestStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientExposureManifestStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LenientExposureManifest item = LenientExposureManifests.newLenientExposureManifest("code-175", "name-980");
        item.setStatus(LenientExposureManifestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientExposureManifestStatus.CREATED), "move");
    }
}
