package com.acme.finance.revrec.standaloneprice.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceGroupTest {
    @Test
    void startsInNew() {
        StandalonePriceGroup item = StandalonePriceGroups.newStandalonePriceGroup("code-689", "name-257");
        assertEquals(StandalonePriceGroupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        StandalonePriceGroup item = StandalonePriceGroups.newStandalonePriceGroup("code-689", "name-257");
        try {
            item.moveTo(StandalonePriceGroupStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceGroupStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StandalonePriceGroup item = StandalonePriceGroups.newStandalonePriceGroup("code-689", "name-257");
        item.setStatus(StandalonePriceGroupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceGroupStatus.NEW), "move");
    }
}
