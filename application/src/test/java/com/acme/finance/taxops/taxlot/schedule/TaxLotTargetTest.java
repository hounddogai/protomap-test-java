package com.acme.finance.taxops.taxlot.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotTargetTest {
    @Test
    void startsInNew() {
        TaxLotTarget item = TaxLotTargets.newTaxLotTarget("code-330", "name-371");
        assertEquals(TaxLotTargetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        TaxLotTarget item = TaxLotTargets.newTaxLotTarget("code-330", "name-371");
        try {
            item.moveTo(TaxLotTargetStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotTargetStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TaxLotTarget item = TaxLotTargets.newTaxLotTarget("code-330", "name-371");
        item.setStatus(TaxLotTargetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotTargetStatus.NEW), "move");
    }
}
