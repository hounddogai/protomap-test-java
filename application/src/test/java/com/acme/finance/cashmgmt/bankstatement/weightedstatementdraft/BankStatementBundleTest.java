package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementBundleTest {
    @Test
    void startsInNew() {
        BankStatementBundle item = BankStatementBundles.newBankStatementBundle("code-937", "label-677");
        assertEquals(BankStatementBundleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        BankStatementBundle item = BankStatementBundles.newBankStatementBundle("code-937", "label-677");
        try {
            item.moveTo(BankStatementBundleStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementBundleStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BankStatementBundle item = BankStatementBundles.newBankStatementBundle("code-937", "label-677");
        item.setStatus(BankStatementBundleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementBundleStatus.NEW), "move");
    }
}
