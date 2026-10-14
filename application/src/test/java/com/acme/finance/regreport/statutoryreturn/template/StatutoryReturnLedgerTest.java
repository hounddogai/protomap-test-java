package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnLedgerTest {
    @Test
    void startsInRequested() {
        StatutoryReturnLedger item = StatutoryReturnLedgers.newStatutoryReturnLedger("code-789", "label-451");
        assertEquals(StatutoryReturnLedgerStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        StatutoryReturnLedger item = StatutoryReturnLedgers.newStatutoryReturnLedger("code-789", "label-451");
        try {
            item.moveTo(StatutoryReturnLedgerStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnLedgerStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StatutoryReturnLedger item = StatutoryReturnLedgers.newStatutoryReturnLedger("code-789", "label-451");
        item.setStatus(StatutoryReturnLedgerStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnLedgerStatus.REQUESTED), "move");
    }
}
