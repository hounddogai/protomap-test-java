package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceSlotTest {
    @Test
    void startsInPlanned() {
        StandalonePriceSlot item = StandalonePriceSlots.newStandalonePriceSlot("code-892", "name-401");
        assertEquals(StandalonePriceSlotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        StandalonePriceSlot item = StandalonePriceSlots.newStandalonePriceSlot("code-892", "name-401");
        try {
            item.moveTo(StandalonePriceSlotStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceSlotStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StandalonePriceSlot item = StandalonePriceSlots.newStandalonePriceSlot("code-892", "name-401");
        item.setStatus(StandalonePriceSlotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceSlotStatus.PLANNED), "move");
    }
}
