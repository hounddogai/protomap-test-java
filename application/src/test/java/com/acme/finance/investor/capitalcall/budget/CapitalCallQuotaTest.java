package com.acme.finance.investor.capitalcall.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallQuotaTest {
    @Test
    void startsInDraft() {
        CapitalCallQuota item = CapitalCallQuotas.newCapitalCallQuota("code-297", "label-117");
        assertEquals(CapitalCallQuotaStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        CapitalCallQuota item = CapitalCallQuotas.newCapitalCallQuota("code-297", "label-117");
        try {
            item.moveTo(CapitalCallQuotaStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallQuotaStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CapitalCallQuota item = CapitalCallQuotas.newCapitalCallQuota("code-297", "label-117");
        item.setStatus(CapitalCallQuotaStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallQuotaStatus.DRAFT), "move");
    }
}
