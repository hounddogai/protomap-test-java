package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultLeaseTargetTest {
    @Test
    void startsInCreated() {
        DefaultLeaseTarget item = DefaultLeaseTargets.newDefaultLeaseTarget("code-173", "label-460");
        assertEquals(DefaultLeaseTargetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        DefaultLeaseTarget item = DefaultLeaseTargets.newDefaultLeaseTarget("code-173", "label-460");
        try {
            item.moveTo(DefaultLeaseTargetStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultLeaseTargetStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultLeaseTarget item = DefaultLeaseTargets.newDefaultLeaseTarget("code-173", "label-460");
        item.setStatus(DefaultLeaseTargetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultLeaseTargetStatus.CREATED), "move");
    }
}
