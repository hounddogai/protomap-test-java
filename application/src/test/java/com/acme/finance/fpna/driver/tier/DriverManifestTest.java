package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverManifestTest {
    @Test
    void startsInDraft() {
        DriverManifest item = DriverManifests.newDriverManifest("code-678", "name-334");
        assertEquals(DriverManifestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        DriverManifest item = DriverManifests.newDriverManifest("code-678", "name-334");
        try {
            item.moveTo(DriverManifestStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverManifestStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DriverManifest item = DriverManifests.newDriverManifest("code-678", "name-334");
        item.setStatus(DriverManifestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverManifestStatus.DRAFT), "move");
    }
}
