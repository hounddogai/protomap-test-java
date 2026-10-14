package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingPolicyBreachMetricTest {
    @Test
    void startsInCreated() {
        RollingPolicyBreachMetric item = RollingPolicyBreachMetrics.newRollingPolicyBreachMetric("code-298", "title-798");
        assertEquals(RollingPolicyBreachMetricStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RollingPolicyBreachMetric item = RollingPolicyBreachMetrics.newRollingPolicyBreachMetric("code-298", "title-798");
        try {
            item.moveTo(RollingPolicyBreachMetricStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingPolicyBreachMetricStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingPolicyBreachMetric item = RollingPolicyBreachMetrics.newRollingPolicyBreachMetric("code-298", "title-798");
        item.setStatus(RollingPolicyBreachMetricStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingPolicyBreachMetricStatus.CREATED), "move");
    }
}
