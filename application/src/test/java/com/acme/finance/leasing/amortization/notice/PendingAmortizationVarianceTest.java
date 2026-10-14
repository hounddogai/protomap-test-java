package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAmortizationVarianceTest {
    @Test
    void startsInDraft() {
        PendingAmortizationVariance item = PendingAmortizationVariances.newPendingAmortizationVariance("code-397", "title-206");
        assertEquals(PendingAmortizationVarianceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PendingAmortizationVariance item = PendingAmortizationVariances.newPendingAmortizationVariance("code-397", "title-206");
        try {
            item.moveTo(PendingAmortizationVarianceStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingAmortizationVarianceStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PendingAmortizationVariance item = PendingAmortizationVariances.newPendingAmortizationVariance("code-397", "title-206");
        item.setStatus(PendingAmortizationVarianceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingAmortizationVarianceStatus.DRAFT), "move");
    }
}
