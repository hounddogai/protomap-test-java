package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementQuotaTest {
    @Test
    void startsInOpen() {
        BankStatementQuota item = BankStatementQuotas.newBankStatementQuota("code-444", "title-353");
        assertEquals(BankStatementQuotaStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        BankStatementQuota item = BankStatementQuotas.newBankStatementQuota("code-444", "title-353");
        try {
            item.moveTo(BankStatementQuotaStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementQuotaStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        BankStatementQuota item = BankStatementQuotas.newBankStatementQuota("code-444", "title-353");
        item.setStatus(BankStatementQuotaStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementQuotaStatus.OPEN), "move");
    }
}
