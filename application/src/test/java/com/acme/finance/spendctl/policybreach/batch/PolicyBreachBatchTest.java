package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachBatchTest {
    @Test
    void startsInCreated() {
        PolicyBreachBatch item = PolicyBreachBatches.newPolicyBreachBatch("code-592", "name-218");
        assertEquals(PolicyBreachBatchStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PolicyBreachBatch item = PolicyBreachBatches.newPolicyBreachBatch("code-592", "name-218");
        try {
            item.moveTo(PolicyBreachBatchStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachBatchStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PolicyBreachBatch item = PolicyBreachBatches.newPolicyBreachBatch("code-592", "name-218");
        item.setStatus(PolicyBreachBatchStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachBatchStatus.CREATED), "move");
    }
}
