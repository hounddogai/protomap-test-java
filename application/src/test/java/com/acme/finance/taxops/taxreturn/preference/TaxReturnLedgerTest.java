package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnLedgerTest {
    @Test
    void startsInRequested() {
        TaxReturnLedger item = TaxReturnLedgers.newTaxReturnLedger("code-521", "title-697");
        assertEquals(TaxReturnLedgerStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        TaxReturnLedger item = TaxReturnLedgers.newTaxReturnLedger("code-521", "title-697");
        try {
            item.moveTo(TaxReturnLedgerStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnLedgerStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TaxReturnLedger item = TaxReturnLedgers.newTaxReturnLedger("code-521", "title-697");
        item.setStatus(TaxReturnLedgerStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnLedgerStatus.REQUESTED), "move");
    }
}
