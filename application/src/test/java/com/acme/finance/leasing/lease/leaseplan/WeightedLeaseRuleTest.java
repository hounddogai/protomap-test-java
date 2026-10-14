package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedLeaseRuleTest {
    @Test
    void startsInPlanned() {
        WeightedLeaseRule item = WeightedLeaseRules.newWeightedLeaseRule("code-291", "label-41");
        assertEquals(WeightedLeaseRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        WeightedLeaseRule item = WeightedLeaseRules.newWeightedLeaseRule("code-291", "label-41");
        try {
            item.moveTo(WeightedLeaseRuleStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedLeaseRuleStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WeightedLeaseRule item = WeightedLeaseRules.newWeightedLeaseRule("code-291", "label-41");
        item.setStatus(WeightedLeaseRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedLeaseRuleStatus.PLANNED), "move");
    }
}
