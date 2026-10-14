package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnSlotTest {
    @Test
    void startsInCreated() {
        TaxReturnSlot item = TaxReturnSlots.newTaxReturnSlot("code-953", "title-64");
        assertEquals(TaxReturnSlotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        TaxReturnSlot item = TaxReturnSlots.newTaxReturnSlot("code-953", "title-64");
        try {
            item.moveTo(TaxReturnSlotStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnSlotStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TaxReturnSlot item = TaxReturnSlots.newTaxReturnSlot("code-953", "title-64");
        item.setStatus(TaxReturnSlotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnSlotStatus.CREATED), "move");
    }
}
