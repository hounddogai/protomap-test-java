package com.acme.finance.credit.exposure.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackExposureBudgetTest {
    @Test
    void startsInCreated() {
        FallbackExposureBudget item = FallbackExposureBudgets.newFallbackExposureBudget("code-929", "name-153");
        assertEquals(FallbackExposureBudgetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        FallbackExposureBudget item = FallbackExposureBudgets.newFallbackExposureBudget("code-929", "name-153");
        try {
            item.moveTo(FallbackExposureBudgetStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackExposureBudgetStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        FallbackExposureBudget item = FallbackExposureBudgets.newFallbackExposureBudget("code-929", "name-153");
        item.setStatus(FallbackExposureBudgetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackExposureBudgetStatus.CREATED), "move");
    }
}
