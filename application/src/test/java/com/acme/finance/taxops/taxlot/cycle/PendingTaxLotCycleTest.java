package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTaxLotCycleTest {
    @Test
    void startsInCreated() {
        PendingTaxLotCycle item = PendingTaxLotCycles.newPendingTaxLotCycle("code-573", "name-171");
        assertEquals(PendingTaxLotCycleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PendingTaxLotCycle item = PendingTaxLotCycles.newPendingTaxLotCycle("code-573", "name-171");
        try {
            item.moveTo(PendingTaxLotCycleStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingTaxLotCycleStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PendingTaxLotCycle item = PendingTaxLotCycles.newPendingTaxLotCycle("code-573", "name-171");
        item.setStatus(PendingTaxLotCycleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingTaxLotCycleStatus.CREATED), "move");
    }
}
