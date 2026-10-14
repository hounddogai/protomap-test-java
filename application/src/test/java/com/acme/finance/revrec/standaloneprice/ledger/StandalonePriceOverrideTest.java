package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceOverrideTest {
    @Test
    void startsInRequested() {
        StandalonePriceOverride item = StandalonePriceOverrides.newStandalonePriceOverride("code-503", "title-809");
        assertEquals(StandalonePriceOverrideStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        StandalonePriceOverride item = StandalonePriceOverrides.newStandalonePriceOverride("code-503", "title-809");
        try {
            item.moveTo(StandalonePriceOverrideStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceOverrideStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StandalonePriceOverride item = StandalonePriceOverrides.newStandalonePriceOverride("code-503", "title-809");
        item.setStatus(StandalonePriceOverrideStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceOverrideStatus.REQUESTED), "move");
    }
}
