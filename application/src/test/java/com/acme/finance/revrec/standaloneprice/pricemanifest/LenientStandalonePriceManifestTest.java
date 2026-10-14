package com.acme.finance.revrec.standaloneprice.pricemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientStandalonePriceManifestTest {
    @Test
    void startsInCreated() {
        LenientStandalonePriceManifest item = LenientStandalonePriceManifests.newLenientStandalonePriceManifest("code-2", "label-161");
        assertEquals(LenientStandalonePriceManifestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        LenientStandalonePriceManifest item = LenientStandalonePriceManifests.newLenientStandalonePriceManifest("code-2", "label-161");
        try {
            item.moveTo(LenientStandalonePriceManifestStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientStandalonePriceManifestStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LenientStandalonePriceManifest item = LenientStandalonePriceManifests.newLenientStandalonePriceManifest("code-2", "label-161");
        item.setStatus(LenientStandalonePriceManifestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientStandalonePriceManifestStatus.CREATED), "move");
    }
}
