package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineEstimateTest {
    @Test
    void startsInDraft() {
        CreditLineEstimate item = CreditLineEstimates.newCreditLineEstimate("code-967", "name-409");
        assertEquals(CreditLineEstimateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        CreditLineEstimate item = CreditLineEstimates.newCreditLineEstimate("code-967", "name-409");
        try {
            item.moveTo(CreditLineEstimateStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineEstimateStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CreditLineEstimate item = CreditLineEstimates.newCreditLineEstimate("code-967", "name-409");
        item.setStatus(CreditLineEstimateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineEstimateStatus.DRAFT), "move");
    }
}
