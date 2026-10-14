package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalExposureManifestTest {
    @Test
    void startsInProposed() {
        RegionalExposureManifest item = RegionalExposureManifests.newRegionalExposureManifest("code-835", "label-675");
        assertEquals(RegionalExposureManifestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        RegionalExposureManifest item = RegionalExposureManifests.newRegionalExposureManifest("code-835", "label-675");
        try {
            item.moveTo(RegionalExposureManifestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalExposureManifestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RegionalExposureManifest item = RegionalExposureManifests.newRegionalExposureManifest("code-835", "label-675");
        item.setStatus(RegionalExposureManifestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalExposureManifestStatus.PROPOSED), "move");
    }
}
