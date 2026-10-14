package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyFundMetricTest {
    @Test
    void startsInDraft() {
        LegacyFundMetric item = LegacyFundMetrics.newLegacyFundMetric("code-188", "title-660");
        assertEquals(LegacyFundMetricStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        LegacyFundMetric item = LegacyFundMetrics.newLegacyFundMetric("code-188", "title-660");
        try {
            item.moveTo(LegacyFundMetricStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyFundMetricStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LegacyFundMetric item = LegacyFundMetrics.newLegacyFundMetric("code-188", "title-660");
        item.setStatus(LegacyFundMetricStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyFundMetricStatus.DRAFT), "move");
    }
}
