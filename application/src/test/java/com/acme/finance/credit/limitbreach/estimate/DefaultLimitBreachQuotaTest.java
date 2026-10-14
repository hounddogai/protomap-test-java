package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultLimitBreachQuotaTest {
    @Test
    void startsInPlanned() {
        DefaultLimitBreachQuota item = DefaultLimitBreachQuotas.newDefaultLimitBreachQuota("code-536", "title-708");
        assertEquals(DefaultLimitBreachQuotaStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        DefaultLimitBreachQuota item = DefaultLimitBreachQuotas.newDefaultLimitBreachQuota("code-536", "title-708");
        try {
            item.moveTo(DefaultLimitBreachQuotaStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultLimitBreachQuotaStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DefaultLimitBreachQuota item = DefaultLimitBreachQuotas.newDefaultLimitBreachQuota("code-536", "title-708");
        item.setStatus(DefaultLimitBreachQuotaStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultLimitBreachQuotaStatus.PLANNED), "move");
    }
}
