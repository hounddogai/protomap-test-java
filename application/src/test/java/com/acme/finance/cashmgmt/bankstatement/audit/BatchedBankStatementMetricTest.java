package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedBankStatementMetricTest {
    @Test
    void startsInCreated() {
        BatchedBankStatementMetric item = BatchedBankStatementMetrics.newBatchedBankStatementMetric("code-650", "name-823");
        assertEquals(BatchedBankStatementMetricStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        BatchedBankStatementMetric item = BatchedBankStatementMetrics.newBatchedBankStatementMetric("code-650", "name-823");
        try {
            item.moveTo(BatchedBankStatementMetricStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedBankStatementMetricStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BatchedBankStatementMetric item = BatchedBankStatementMetrics.newBatchedBankStatementMetric("code-650", "name-823");
        item.setStatus(BatchedBankStatementMetricStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedBankStatementMetricStatus.CREATED), "move");
    }
}
