package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachSegmentTest {
    @Test
    void startsInPlanned() {
        PolicyBreachSegment item = PolicyBreachSegments.newPolicyBreachSegment("code-632", "label-211");
        assertEquals(PolicyBreachSegmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        PolicyBreachSegment item = PolicyBreachSegments.newPolicyBreachSegment("code-632", "label-211");
        try {
            item.moveTo(PolicyBreachSegmentStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachSegmentStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PolicyBreachSegment item = PolicyBreachSegments.newPolicyBreachSegment("code-632", "label-211");
        item.setStatus(PolicyBreachSegmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachSegmentStatus.PLANNED), "move");
    }
}
