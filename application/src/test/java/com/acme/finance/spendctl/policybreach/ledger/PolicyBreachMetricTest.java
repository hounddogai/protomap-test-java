package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachMetricTest {
    @Test
    void startsInOpen() {
        PolicyBreachMetric item = PolicyBreachMetrics.newPolicyBreachMetric("code-189", "title-585");
        assertEquals(PolicyBreachMetricStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PolicyBreachMetric item = PolicyBreachMetrics.newPolicyBreachMetric("code-189", "title-585");
        try {
            item.moveTo(PolicyBreachMetricStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachMetricStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PolicyBreachMetric item = PolicyBreachMetrics.newPolicyBreachMetric("code-189", "title-585");
        item.setStatus(PolicyBreachMetricStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachMetricStatus.OPEN), "move");
    }
}
