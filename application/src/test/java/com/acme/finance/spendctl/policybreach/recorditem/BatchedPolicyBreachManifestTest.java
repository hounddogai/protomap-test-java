package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPolicyBreachManifestTest {
    @Test
    void startsInOpen() {
        BatchedPolicyBreachManifest item = BatchedPolicyBreachManifests.newBatchedPolicyBreachManifest("code-710", "name-182");
        assertEquals(BatchedPolicyBreachManifestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        BatchedPolicyBreachManifest item = BatchedPolicyBreachManifests.newBatchedPolicyBreachManifest("code-710", "name-182");
        try {
            item.moveTo(BatchedPolicyBreachManifestStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPolicyBreachManifestStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        BatchedPolicyBreachManifest item = BatchedPolicyBreachManifests.newBatchedPolicyBreachManifest("code-710", "name-182");
        item.setStatus(BatchedPolicyBreachManifestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPolicyBreachManifestStatus.OPEN), "move");
    }
}
