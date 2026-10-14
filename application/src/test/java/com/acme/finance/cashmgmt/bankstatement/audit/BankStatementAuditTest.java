package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementAuditTest {
    @Test
    void startsInRequested() {
        BankStatementAudit item = BankStatementAudits.newBankStatementAudit("code-858", "title-456");
        assertEquals(BankStatementAuditStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        BankStatementAudit item = BankStatementAudits.newBankStatementAudit("code-858", "title-456");
        try {
            item.moveTo(BankStatementAuditStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementAuditStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BankStatementAudit item = BankStatementAudits.newBankStatementAudit("code-858", "title-456");
        item.setStatus(BankStatementAuditStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementAuditStatus.REQUESTED), "move");
    }
}
