package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingQuotaTest {
    @Test
    void startsInDraft() {
        WithholdingQuota item = WithholdingQuotas.newWithholdingQuota("code-288", "name-217");
        assertEquals(WithholdingQuotaStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        WithholdingQuota item = WithholdingQuotas.newWithholdingQuota("code-288", "name-217");
        try {
            item.moveTo(WithholdingQuotaStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingQuotaStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WithholdingQuota item = WithholdingQuotas.newWithholdingQuota("code-288", "name-217");
        item.setStatus(WithholdingQuotaStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingQuotaStatus.DRAFT), "move");
    }
}
