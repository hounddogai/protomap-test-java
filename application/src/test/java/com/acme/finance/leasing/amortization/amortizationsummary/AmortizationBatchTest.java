package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationBatchTest {
    @Test
    void startsInOpen() {
        AmortizationBatch item = AmortizationBatches.newAmortizationBatch("code-607", "title-196");
        assertEquals(AmortizationBatchStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        AmortizationBatch item = AmortizationBatches.newAmortizationBatch("code-607", "title-196");
        try {
            item.moveTo(AmortizationBatchStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationBatchStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AmortizationBatch item = AmortizationBatches.newAmortizationBatch("code-607", "title-196");
        item.setStatus(AmortizationBatchStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationBatchStatus.OPEN), "move");
    }
}
