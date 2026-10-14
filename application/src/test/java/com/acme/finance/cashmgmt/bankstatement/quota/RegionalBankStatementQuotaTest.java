package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBankStatementQuotaTest {
    @Test
    void startsInDraft() {
        RegionalBankStatementQuota item = RegionalBankStatementQuotas.newRegionalBankStatementQuota("code-982", "title-324");
        assertEquals(RegionalBankStatementQuotaStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        RegionalBankStatementQuota item = RegionalBankStatementQuotas.newRegionalBankStatementQuota("code-982", "title-324");
        try {
            item.moveTo(RegionalBankStatementQuotaStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalBankStatementQuotaStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalBankStatementQuota item = RegionalBankStatementQuotas.newRegionalBankStatementQuota("code-982", "title-324");
        item.setStatus(RegionalBankStatementQuotaStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalBankStatementQuotaStatus.DRAFT), "move");
    }
}
