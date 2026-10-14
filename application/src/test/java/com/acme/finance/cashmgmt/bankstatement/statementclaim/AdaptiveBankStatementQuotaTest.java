package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveBankStatementQuotaTest {
    @Test
    void startsInPlanned() {
        AdaptiveBankStatementQuota item = AdaptiveBankStatementQuotas.newAdaptiveBankStatementQuota("code-854", "name-878");
        assertEquals(AdaptiveBankStatementQuotaStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        AdaptiveBankStatementQuota item = AdaptiveBankStatementQuotas.newAdaptiveBankStatementQuota("code-854", "name-878");
        try {
            item.moveTo(AdaptiveBankStatementQuotaStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveBankStatementQuotaStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AdaptiveBankStatementQuota item = AdaptiveBankStatementQuotas.newAdaptiveBankStatementQuota("code-854", "name-878");
        item.setStatus(AdaptiveBankStatementQuotaStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveBankStatementQuotaStatus.PLANNED), "move");
    }
}
