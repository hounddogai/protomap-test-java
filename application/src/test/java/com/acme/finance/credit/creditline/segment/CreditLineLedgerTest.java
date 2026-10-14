package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineLedgerTest {
    @Test
    void startsInNew() {
        CreditLineLedger item = CreditLineLedgers.newCreditLineLedger("code-455", "name-955");
        assertEquals(CreditLineLedgerStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        CreditLineLedger item = CreditLineLedgers.newCreditLineLedger("code-455", "name-955");
        try {
            item.moveTo(CreditLineLedgerStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineLedgerStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CreditLineLedger item = CreditLineLedgers.newCreditLineLedger("code-455", "name-955");
        item.setStatus(CreditLineLedgerStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineLedgerStatus.NEW), "move");
    }
}
