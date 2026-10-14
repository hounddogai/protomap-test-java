package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseTargetTest {
    @Test
    void startsInCreated() {
        LeaseTarget item = LeaseTargets.newLeaseTarget("code-606", "label-932");
        assertEquals(LeaseTargetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LeaseTarget item = LeaseTargets.newLeaseTarget("code-606", "label-932");
        try {
            item.moveTo(LeaseTargetStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseTargetStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LeaseTarget item = LeaseTargets.newLeaseTarget("code-606", "label-932");
        item.setStatus(LeaseTargetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseTargetStatus.CREATED), "move");
    }
}
