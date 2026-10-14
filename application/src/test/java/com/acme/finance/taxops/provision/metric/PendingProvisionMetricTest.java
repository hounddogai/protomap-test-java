package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingProvisionMetricTest {
    @Test
    void startsInProposed() {
        PendingProvisionMetric item = PendingProvisionMetrics.newPendingProvisionMetric("code-959", "name-208");
        assertEquals(PendingProvisionMetricStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PendingProvisionMetric item = PendingProvisionMetrics.newPendingProvisionMetric("code-959", "name-208");
        try {
            item.moveTo(PendingProvisionMetricStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingProvisionMetricStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingProvisionMetric item = PendingProvisionMetrics.newPendingProvisionMetric("code-959", "name-208");
        item.setStatus(PendingProvisionMetricStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingProvisionMetricStatus.PROPOSED), "move");
    }
}
