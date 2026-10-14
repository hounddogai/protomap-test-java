package com.acme.finance.credit.limitbreach.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyLimitBreachSlotTest {
    @Test
    void startsInPlanned() {
        LegacyLimitBreachSlot item = LegacyLimitBreachSlots.newLegacyLimitBreachSlot("code-180", "name-666");
        assertEquals(LegacyLimitBreachSlotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        LegacyLimitBreachSlot item = LegacyLimitBreachSlots.newLegacyLimitBreachSlot("code-180", "name-666");
        try {
            item.moveTo(LegacyLimitBreachSlotStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyLimitBreachSlotStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LegacyLimitBreachSlot item = LegacyLimitBreachSlots.newLegacyLimitBreachSlot("code-180", "name-666");
        item.setStatus(LegacyLimitBreachSlotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyLimitBreachSlotStatus.PLANNED), "move");
    }
}
