package com.acme.finance.investor.fund.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundLedgerTest {
    @Test
    void startsInIdle() {
        FundLedger item = FundLedgers.newFundLedger("code-185", "name-44");
        assertEquals(FundLedgerStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        FundLedger item = FundLedgers.newFundLedger("code-185", "name-44");
        try {
            item.moveTo(FundLedgerStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundLedgerStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FundLedger item = FundLedgers.newFundLedger("code-185", "name-44");
        item.setStatus(FundLedgerStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundLedgerStatus.IDLE), "move");
    }
}
