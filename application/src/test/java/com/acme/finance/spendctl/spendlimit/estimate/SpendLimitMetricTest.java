package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitMetricTest {
    @Test
    void startsInPlanned() {
        SpendLimitMetric item = SpendLimitMetrics.newSpendLimitMetric("code-674", "title-912");
        assertEquals(SpendLimitMetricStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        SpendLimitMetric item = SpendLimitMetrics.newSpendLimitMetric("code-674", "title-912");
        try {
            item.moveTo(SpendLimitMetricStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitMetricStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SpendLimitMetric item = SpendLimitMetrics.newSpendLimitMetric("code-674", "title-912");
        item.setStatus(SpendLimitMetricStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitMetricStatus.PLANNED), "move");
    }
}
