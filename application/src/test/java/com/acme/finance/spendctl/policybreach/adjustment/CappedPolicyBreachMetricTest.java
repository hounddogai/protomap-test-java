package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachMetricTest {
    @Test
    void startsInProposed() {
        CappedPolicyBreachMetric item = CappedPolicyBreachMetrics.newCappedPolicyBreachMetric("code-554", "title-365");
        assertEquals(CappedPolicyBreachMetricStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CappedPolicyBreachMetric item = CappedPolicyBreachMetrics.newCappedPolicyBreachMetric("code-554", "title-365");
        try {
            item.moveTo(CappedPolicyBreachMetricStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedPolicyBreachMetricStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CappedPolicyBreachMetric item = CappedPolicyBreachMetrics.newCappedPolicyBreachMetric("code-554", "title-365");
        item.setStatus(CappedPolicyBreachMetricStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedPolicyBreachMetricStatus.PROPOSED), "move");
    }
}
