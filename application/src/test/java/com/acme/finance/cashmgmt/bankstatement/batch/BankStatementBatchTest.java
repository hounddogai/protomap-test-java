package com.acme.finance.cashmgmt.bankstatement.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementBatchTest {
    @Test
    void startsInCreated() {
        BankStatementBatch item = BankStatementBatches.newBankStatementBatch("code-652", "label-554");
        assertEquals(BankStatementBatchStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        BankStatementBatch item = BankStatementBatches.newBankStatementBatch("code-652", "label-554");
        try {
            item.moveTo(BankStatementBatchStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementBatchStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BankStatementBatch item = BankStatementBatches.newBankStatementBatch("code-652", "label-554");
        item.setStatus(BankStatementBatchStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementBatchStatus.CREATED), "move");
    }
}
