package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachQuotaTest {
    @Test
    void startsInNew() {
        LimitBreachQuota item = LimitBreachQuotas.newLimitBreachQuota("code-237", "title-183");
        assertEquals(LimitBreachQuotaStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        LimitBreachQuota item = LimitBreachQuotas.newLimitBreachQuota("code-237", "title-183");
        try {
            item.moveTo(LimitBreachQuotaStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachQuotaStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LimitBreachQuota item = LimitBreachQuotas.newLimitBreachQuota("code-237", "title-183");
        item.setStatus(LimitBreachQuotaStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachQuotaStatus.NEW), "move");
    }
}
