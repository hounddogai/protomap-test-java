package com.acme.finance.taxops.provision.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionMetricTest {
    @Test
    void startsInOpen() {
        ProvisionMetric item = ProvisionMetrics.newProvisionMetric("code-30", "label-771");
        assertEquals(ProvisionMetricStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ProvisionMetric item = ProvisionMetrics.newProvisionMetric("code-30", "label-771");
        try {
            item.moveTo(ProvisionMetricStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionMetricStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ProvisionMetric item = ProvisionMetrics.newProvisionMetric("code-30", "label-771");
        item.setStatus(ProvisionMetricStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionMetricStatus.OPEN), "move");
    }
}
