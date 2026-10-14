package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPolicyBreachOverrideTest {
    @Test
    void startsInIdle() {
        BatchedPolicyBreachOverride item = BatchedPolicyBreachOverrides.newBatchedPolicyBreachOverride("code-699", "title-903");
        assertEquals(BatchedPolicyBreachOverrideStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        BatchedPolicyBreachOverride item = BatchedPolicyBreachOverrides.newBatchedPolicyBreachOverride("code-699", "title-903");
        try {
            item.moveTo(BatchedPolicyBreachOverrideStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPolicyBreachOverrideStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BatchedPolicyBreachOverride item = BatchedPolicyBreachOverrides.newBatchedPolicyBreachOverride("code-699", "title-903");
        item.setStatus(BatchedPolicyBreachOverrideStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPolicyBreachOverrideStatus.IDLE), "move");
    }
}
