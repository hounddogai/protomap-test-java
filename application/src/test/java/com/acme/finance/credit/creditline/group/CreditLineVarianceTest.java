package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineVarianceTest {
    @Test
    void startsInPlanned() {
        CreditLineVariance item = CreditLineVariances.newCreditLineVariance("code-3", "name-633");
        assertEquals(CreditLineVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        CreditLineVariance item = CreditLineVariances.newCreditLineVariance("code-3", "name-633");
        try {
            item.moveTo(CreditLineVarianceStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineVarianceStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CreditLineVariance item = CreditLineVariances.newCreditLineVariance("code-3", "name-633");
        item.setStatus(CreditLineVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineVarianceStatus.PLANNED), "move");
    }
}
