package com.acme.finance.revrec.standaloneprice.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceManifestTest {
    @Test
    void startsInCreated() {
        StandalonePriceManifest item = StandalonePriceManifests.newStandalonePriceManifest("code-961", "title-410");
        assertEquals(StandalonePriceManifestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        StandalonePriceManifest item = StandalonePriceManifests.newStandalonePriceManifest("code-961", "title-410");
        try {
            item.moveTo(StandalonePriceManifestStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceManifestStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StandalonePriceManifest item = StandalonePriceManifests.newStandalonePriceManifest("code-961", "title-410");
        item.setStatus(StandalonePriceManifestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceManifestStatus.CREATED), "move");
    }
}
