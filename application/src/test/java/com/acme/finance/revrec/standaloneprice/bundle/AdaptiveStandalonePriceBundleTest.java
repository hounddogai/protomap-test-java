package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveStandalonePriceBundleTest {
    @Test
    void startsInCreated() {
        AdaptiveStandalonePriceBundle item = AdaptiveStandalonePriceBundles.newAdaptiveStandalonePriceBundle("code-625", "label-676");
        assertEquals(AdaptiveStandalonePriceBundleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        AdaptiveStandalonePriceBundle item = AdaptiveStandalonePriceBundles.newAdaptiveStandalonePriceBundle("code-625", "label-676");
        try {
            item.moveTo(AdaptiveStandalonePriceBundleStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveStandalonePriceBundleStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptiveStandalonePriceBundle item = AdaptiveStandalonePriceBundles.newAdaptiveStandalonePriceBundle("code-625", "label-676");
        item.setStatus(AdaptiveStandalonePriceBundleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveStandalonePriceBundleStatus.CREATED), "move");
    }
}
