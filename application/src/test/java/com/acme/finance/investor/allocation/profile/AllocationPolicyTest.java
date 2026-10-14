package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationPolicyTest {
    @Test
    void startsInNew() {
        AllocationPolicy item = AllocationPolicies.newAllocationPolicy("code-157", "label-547");
        assertEquals(AllocationPolicyStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        AllocationPolicy item = AllocationPolicies.newAllocationPolicy("code-157", "label-547");
        try {
            item.moveTo(AllocationPolicyStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationPolicyStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AllocationPolicy item = AllocationPolicies.newAllocationPolicy("code-157", "label-547");
        item.setStatus(AllocationPolicyStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationPolicyStatus.NEW), "move");
    }
}
