package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptMetricTest {
    @Test
    void startsInOpen() {
        ReceiptMetric item = ReceiptMetrics.newReceiptMetric("code-578", "label-224");
        assertEquals(ReceiptMetricStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ReceiptMetric item = ReceiptMetrics.newReceiptMetric("code-578", "label-224");
        try {
            item.moveTo(ReceiptMetricStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptMetricStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ReceiptMetric item = ReceiptMetrics.newReceiptMetric("code-578", "label-224");
        item.setStatus(ReceiptMetricStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptMetricStatus.OPEN), "move");
    }
}
