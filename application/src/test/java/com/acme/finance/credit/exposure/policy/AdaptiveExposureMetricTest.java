package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveExposureMetricTest {
    @Test
    void startsInProposed() {
        AdaptiveExposureMetric item = AdaptiveExposureMetrics.newAdaptiveExposureMetric("code-634", "label-341");
        assertEquals(AdaptiveExposureMetricStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        AdaptiveExposureMetric item = AdaptiveExposureMetrics.newAdaptiveExposureMetric("code-634", "label-341");
        try {
            item.moveTo(AdaptiveExposureMetricStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveExposureMetricStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AdaptiveExposureMetric item = AdaptiveExposureMetrics.newAdaptiveExposureMetric("code-634", "label-341");
        item.setStatus(AdaptiveExposureMetricStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveExposureMetricStatus.PROPOSED), "move");
    }
}
