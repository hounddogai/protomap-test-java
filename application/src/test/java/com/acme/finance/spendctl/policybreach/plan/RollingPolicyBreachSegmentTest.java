package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingPolicyBreachSegmentTest {
    @Test
    void startsInOpen() {
        RollingPolicyBreachSegment item = RollingPolicyBreachSegments.newRollingPolicyBreachSegment("code-117", "label-69");
        assertEquals(RollingPolicyBreachSegmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        RollingPolicyBreachSegment item = RollingPolicyBreachSegments.newRollingPolicyBreachSegment("code-117", "label-69");
        try {
            item.moveTo(RollingPolicyBreachSegmentStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingPolicyBreachSegmentStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RollingPolicyBreachSegment item = RollingPolicyBreachSegments.newRollingPolicyBreachSegment("code-117", "label-69");
        item.setStatus(RollingPolicyBreachSegmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingPolicyBreachSegmentStatus.OPEN), "move");
    }
}
