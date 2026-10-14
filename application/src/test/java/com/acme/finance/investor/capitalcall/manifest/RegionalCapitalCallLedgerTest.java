package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCapitalCallLedgerTest {
    @Test
    void startsInIdle() {
        RegionalCapitalCallLedger item = RegionalCapitalCallLedgers.newRegionalCapitalCallLedger("code-675", "title-582");
        assertEquals(RegionalCapitalCallLedgerStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        RegionalCapitalCallLedger item = RegionalCapitalCallLedgers.newRegionalCapitalCallLedger("code-675", "title-582");
        try {
            item.moveTo(RegionalCapitalCallLedgerStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalCapitalCallLedgerStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RegionalCapitalCallLedger item = RegionalCapitalCallLedgers.newRegionalCapitalCallLedger("code-675", "title-582");
        item.setStatus(RegionalCapitalCallLedgerStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalCapitalCallLedgerStatus.IDLE), "move");
    }
}
