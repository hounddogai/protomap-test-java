package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalTaxReturnLedgerTest {
    @Test
    void startsInPlanned() {
        GlobalTaxReturnLedger item = GlobalTaxReturnLedgers.newGlobalTaxReturnLedger("code-968", "label-547");
        assertEquals(GlobalTaxReturnLedgerStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        GlobalTaxReturnLedger item = GlobalTaxReturnLedgers.newGlobalTaxReturnLedger("code-968", "label-547");
        try {
            item.moveTo(GlobalTaxReturnLedgerStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalTaxReturnLedgerStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        GlobalTaxReturnLedger item = GlobalTaxReturnLedgers.newGlobalTaxReturnLedger("code-968", "label-547");
        item.setStatus(GlobalTaxReturnLedgerStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalTaxReturnLedgerStatus.PLANNED), "move");
    }
}
