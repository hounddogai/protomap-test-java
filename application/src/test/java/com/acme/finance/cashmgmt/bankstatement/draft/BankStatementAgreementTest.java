package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementAgreementTest {
    @Test
    void startsInDraft() {
        BankStatementAgreement item = BankStatementAgreements.newBankStatementAgreement("code-105", "name-151");
        assertEquals(BankStatementAgreementStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        BankStatementAgreement item = BankStatementAgreements.newBankStatementAgreement("code-105", "name-151");
        try {
            item.moveTo(BankStatementAgreementStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementAgreementStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BankStatementAgreement item = BankStatementAgreements.newBankStatementAgreement("code-105", "name-151");
        item.setStatus(BankStatementAgreementStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementAgreementStatus.DRAFT), "move");
    }
}
