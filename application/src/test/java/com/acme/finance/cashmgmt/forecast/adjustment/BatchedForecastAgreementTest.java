package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedForecastAgreementTest {
    @Test
    void startsInPlanned() {
        BatchedForecastAgreement item = BatchedForecastAgreements.newBatchedForecastAgreement("code-487", "name-667");
        assertEquals(BatchedForecastAgreementStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        BatchedForecastAgreement item = BatchedForecastAgreements.newBatchedForecastAgreement("code-487", "name-667");
        try {
            item.moveTo(BatchedForecastAgreementStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedForecastAgreementStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BatchedForecastAgreement item = BatchedForecastAgreements.newBatchedForecastAgreement("code-487", "name-667");
        item.setStatus(BatchedForecastAgreementStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedForecastAgreementStatus.PLANNED), "move");
    }
}
