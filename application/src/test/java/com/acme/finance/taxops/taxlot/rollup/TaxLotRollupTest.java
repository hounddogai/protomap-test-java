package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotRollupTest {
    @Test
    void startsInRequested() {
        TaxLotRollup item = TaxLotRollups.newTaxLotRollup("code-708", "label-238");
        assertEquals(TaxLotRollupStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        TaxLotRollup item = TaxLotRollups.newTaxLotRollup("code-708", "label-238");
        try {
            item.moveTo(TaxLotRollupStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotRollupStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TaxLotRollup item = TaxLotRollups.newTaxLotRollup("code-708", "label-238");
        item.setStatus(TaxLotRollupStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotRollupStatus.REQUESTED), "move");
    }
}
