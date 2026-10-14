package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceLedgerTest {
    @Test
    void startsInNew() {
        VarianceLedger item = VarianceLedgers.newVarianceLedger("code-715", "title-66");
        assertEquals(VarianceLedgerStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        VarianceLedger item = VarianceLedgers.newVarianceLedger("code-715", "title-66");
        try {
            item.moveTo(VarianceLedgerStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceLedgerStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        VarianceLedger item = VarianceLedgers.newVarianceLedger("code-715", "title-66");
        item.setStatus(VarianceLedgerStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceLedgerStatus.NEW), "move");
    }
}
