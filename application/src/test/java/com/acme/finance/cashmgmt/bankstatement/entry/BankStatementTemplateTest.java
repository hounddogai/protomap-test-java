package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementTemplateTest {
    @Test
    void startsInRequested() {
        BankStatementTemplate item = BankStatementTemplates.newBankStatementTemplate("code-776", "name-561");
        assertEquals(BankStatementTemplateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        BankStatementTemplate item = BankStatementTemplates.newBankStatementTemplate("code-776", "name-561");
        try {
            item.moveTo(BankStatementTemplateStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementTemplateStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BankStatementTemplate item = BankStatementTemplates.newBankStatementTemplate("code-776", "name-561");
        item.setStatus(BankStatementTemplateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementTemplateStatus.REQUESTED), "move");
    }
}
