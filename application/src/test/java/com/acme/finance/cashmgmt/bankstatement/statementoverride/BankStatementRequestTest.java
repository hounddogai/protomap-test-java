package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementRequestTest {
    @Test
    void startsInCreated() {
        BankStatementRequest item = BankStatementRequests.newBankStatementRequest("code-435", "label-217");
        assertEquals(BankStatementRequestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        BankStatementRequest item = BankStatementRequests.newBankStatementRequest("code-435", "label-217");
        try {
            item.moveTo(BankStatementRequestStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementRequestStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BankStatementRequest item = BankStatementRequests.newBankStatementRequest("code-435", "label-217");
        item.setStatus(BankStatementRequestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementRequestStatus.CREATED), "move");
    }
}
