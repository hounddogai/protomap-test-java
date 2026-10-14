package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPoolAgreementTest {
    @Test
    void startsInNew() {
        WeightedPoolAgreement item = WeightedPoolAgreements.newWeightedPoolAgreement("code-712", "label-635");
        assertEquals(WeightedPoolAgreementStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        WeightedPoolAgreement item = WeightedPoolAgreements.newWeightedPoolAgreement("code-712", "label-635");
        try {
            item.moveTo(WeightedPoolAgreementStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedPoolAgreementStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedPoolAgreement item = WeightedPoolAgreements.newWeightedPoolAgreement("code-712", "label-635");
        item.setStatus(WeightedPoolAgreementStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedPoolAgreementStatus.NEW), "move");
    }
}
