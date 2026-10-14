package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAllocationPolicyTest {
    @Test
    void startsInRequested() {
        StrictAllocationPolicy item = StrictAllocationPolicies.newStrictAllocationPolicy("code-900", "name-967");
        assertEquals(StrictAllocationPolicyStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        StrictAllocationPolicy item = StrictAllocationPolicies.newStrictAllocationPolicy("code-900", "name-967");
        try {
            item.moveTo(StrictAllocationPolicyStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictAllocationPolicyStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StrictAllocationPolicy item = StrictAllocationPolicies.newStrictAllocationPolicy("code-900", "name-967");
        item.setStatus(StrictAllocationPolicyStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictAllocationPolicyStatus.REQUESTED), "move");
    }
}
