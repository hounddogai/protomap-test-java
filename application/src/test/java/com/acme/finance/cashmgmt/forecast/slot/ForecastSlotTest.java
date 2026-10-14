package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastSlotTest {
    @Test
    void startsInCreated() {
        ForecastSlot item = ForecastSlots.newForecastSlot("code-509", "label-622");
        assertEquals(ForecastSlotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ForecastSlot item = ForecastSlots.newForecastSlot("code-509", "label-622");
        try {
            item.moveTo(ForecastSlotStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastSlotStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ForecastSlot item = ForecastSlots.newForecastSlot("code-509", "label-622");
        item.setStatus(ForecastSlotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastSlotStatus.CREATED), "move");
    }
}
