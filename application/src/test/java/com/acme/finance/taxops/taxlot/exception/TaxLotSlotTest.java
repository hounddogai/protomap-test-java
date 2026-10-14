package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotSlotTest {
    @Test
    void startsInDraft() {
        TaxLotSlot item = TaxLotSlots.newTaxLotSlot("code-50", "title-480");
        assertEquals(TaxLotSlotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        TaxLotSlot item = TaxLotSlots.newTaxLotSlot("code-50", "title-480");
        try {
            item.moveTo(TaxLotSlotStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotSlotStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TaxLotSlot item = TaxLotSlots.newTaxLotSlot("code-50", "title-480");
        item.setStatus(TaxLotSlotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotSlotStatus.DRAFT), "move");
    }
}
