package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceBundleTest {
    @Test
    void startsInCreated() {
        StandalonePriceBundle item = StandalonePriceBundles.newStandalonePriceBundle("code-594", "title-989");
        assertEquals(StandalonePriceBundleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StandalonePriceBundle item = StandalonePriceBundles.newStandalonePriceBundle("code-594", "title-989");
        try {
            item.moveTo(StandalonePriceBundleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceBundleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StandalonePriceBundle item = StandalonePriceBundles.newStandalonePriceBundle("code-594", "title-989");
        item.setStatus(StandalonePriceBundleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceBundleStatus.CREATED), "move");
    }
}
