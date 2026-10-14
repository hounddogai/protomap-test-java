package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedTaxReturnSlotTest {
    @Test
    void startsInPlanned() {
        CappedTaxReturnSlot item = CappedTaxReturnSlots.newCappedTaxReturnSlot("code-501", "name-194");
        assertEquals(CappedTaxReturnSlotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        CappedTaxReturnSlot item = CappedTaxReturnSlots.newCappedTaxReturnSlot("code-501", "name-194");
        try {
            item.moveTo(CappedTaxReturnSlotStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedTaxReturnSlotStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CappedTaxReturnSlot item = CappedTaxReturnSlots.newCappedTaxReturnSlot("code-501", "name-194");
        item.setStatus(CappedTaxReturnSlotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedTaxReturnSlotStatus.PLANNED), "move");
    }
}
