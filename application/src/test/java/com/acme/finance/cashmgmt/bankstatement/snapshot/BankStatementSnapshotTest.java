package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementSnapshotTest {
    @Test
    void startsInProposed() {
        BankStatementSnapshot item = BankStatementSnapshots.newBankStatementSnapshot("code-253", "title-759");
        assertEquals(BankStatementSnapshotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        BankStatementSnapshot item = BankStatementSnapshots.newBankStatementSnapshot("code-253", "title-759");
        try {
            item.moveTo(BankStatementSnapshotStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementSnapshotStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BankStatementSnapshot item = BankStatementSnapshots.newBankStatementSnapshot("code-253", "title-759");
        item.setStatus(BankStatementSnapshotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementSnapshotStatus.PROPOSED), "move");
    }
}
