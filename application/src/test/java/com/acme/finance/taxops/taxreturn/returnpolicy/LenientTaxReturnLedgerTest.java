package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientTaxReturnLedgerTest {
    @Test
    void startsInOpen() {
        LenientTaxReturnLedger item = LenientTaxReturnLedgers.newLenientTaxReturnLedger("code-103", "name-187");
        assertEquals(LenientTaxReturnLedgerStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        LenientTaxReturnLedger item = LenientTaxReturnLedgers.newLenientTaxReturnLedger("code-103", "name-187");
        try {
            item.moveTo(LenientTaxReturnLedgerStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientTaxReturnLedgerStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LenientTaxReturnLedger item = LenientTaxReturnLedgers.newLenientTaxReturnLedger("code-103", "name-187");
        item.setStatus(LenientTaxReturnLedgerStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientTaxReturnLedgerStatus.OPEN), "move");
    }
}
