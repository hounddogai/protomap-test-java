package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotBaselineTest {
    @Test
    void startsInRequested() {
        TaxLotBaseline item = TaxLotBaselines.newTaxLotBaseline("code-556", "title-383");
        assertEquals(TaxLotBaselineStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        TaxLotBaseline item = TaxLotBaselines.newTaxLotBaseline("code-556", "title-383");
        try {
            item.moveTo(TaxLotBaselineStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotBaselineStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TaxLotBaseline item = TaxLotBaselines.newTaxLotBaseline("code-556", "title-383");
        item.setStatus(TaxLotBaselineStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotBaselineStatus.REQUESTED), "move");
    }
}
