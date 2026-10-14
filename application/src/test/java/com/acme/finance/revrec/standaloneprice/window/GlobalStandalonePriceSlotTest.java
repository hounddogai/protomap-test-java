package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalStandalonePriceSlotTest {
    @Test
    void startsInProposed() {
        GlobalStandalonePriceSlot item = GlobalStandalonePriceSlots.newGlobalStandalonePriceSlot("code-134", "name-558");
        assertEquals(GlobalStandalonePriceSlotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        GlobalStandalonePriceSlot item = GlobalStandalonePriceSlots.newGlobalStandalonePriceSlot("code-134", "name-558");
        try {
            item.moveTo(GlobalStandalonePriceSlotStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalStandalonePriceSlotStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalStandalonePriceSlot item = GlobalStandalonePriceSlots.newGlobalStandalonePriceSlot("code-134", "name-558");
        item.setStatus(GlobalStandalonePriceSlotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalStandalonePriceSlotStatus.PROPOSED), "move");
    }
}
