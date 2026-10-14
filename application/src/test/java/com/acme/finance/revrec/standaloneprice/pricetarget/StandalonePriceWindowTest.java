package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceWindowTest {
    @Test
    void startsInRequested() {
        StandalonePriceWindow item = StandalonePriceWindows.newStandalonePriceWindow("code-227", "label-201");
        assertEquals(StandalonePriceWindowStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        StandalonePriceWindow item = StandalonePriceWindows.newStandalonePriceWindow("code-227", "label-201");
        try {
            item.moveTo(StandalonePriceWindowStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceWindowStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StandalonePriceWindow item = StandalonePriceWindows.newStandalonePriceWindow("code-227", "label-201");
        item.setStatus(StandalonePriceWindowStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceWindowStatus.REQUESTED), "move");
    }
}
