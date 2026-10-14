package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnLedgerTest {
    @Test
    void startsInNew() {
        StrictStatutoryReturnLedger item = StrictStatutoryReturnLedgers.newStrictStatutoryReturnLedger("code-908", "title-957");
        assertEquals(StrictStatutoryReturnLedgerStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        StrictStatutoryReturnLedger item = StrictStatutoryReturnLedgers.newStrictStatutoryReturnLedger("code-908", "title-957");
        try {
            item.moveTo(StrictStatutoryReturnLedgerStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictStatutoryReturnLedgerStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictStatutoryReturnLedger item = StrictStatutoryReturnLedgers.newStrictStatutoryReturnLedger("code-908", "title-957");
        item.setStatus(StrictStatutoryReturnLedgerStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictStatutoryReturnLedgerStatus.NEW), "move");
    }
}
