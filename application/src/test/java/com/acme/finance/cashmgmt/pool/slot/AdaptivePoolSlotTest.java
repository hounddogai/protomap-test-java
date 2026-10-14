package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePoolSlotTest {
    @Test
    void startsInCreated() {
        AdaptivePoolSlot item = AdaptivePoolSlots.newAdaptivePoolSlot("code-280", "name-81");
        assertEquals(AdaptivePoolSlotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        AdaptivePoolSlot item = AdaptivePoolSlots.newAdaptivePoolSlot("code-280", "name-81");
        try {
            item.moveTo(AdaptivePoolSlotStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptivePoolSlotStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptivePoolSlot item = AdaptivePoolSlots.newAdaptivePoolSlot("code-280", "name-81");
        item.setStatus(AdaptivePoolSlotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptivePoolSlotStatus.CREATED), "move");
    }
}
