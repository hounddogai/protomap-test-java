package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementVarianceTest {
    @Test
    void startsInIdle() {
        BankStatementVariance item = BankStatementVariances.newBankStatementVariance("code-292", "label-82");
        assertEquals(BankStatementVarianceStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        BankStatementVariance item = BankStatementVariances.newBankStatementVariance("code-292", "label-82");
        try {
            item.moveTo(BankStatementVarianceStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementVarianceStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BankStatementVariance item = BankStatementVariances.newBankStatementVariance("code-292", "label-82");
        item.setStatus(BankStatementVarianceStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementVarianceStatus.IDLE), "move");
    }
}
