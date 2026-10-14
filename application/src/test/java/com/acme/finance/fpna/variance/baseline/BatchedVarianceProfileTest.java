package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedVarianceProfileTest {
    @Test
    void startsInCreated() {
        BatchedVarianceProfile item = BatchedVarianceProfiles.newBatchedVarianceProfile("code-356", "title-328");
        assertEquals(BatchedVarianceProfileStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        BatchedVarianceProfile item = BatchedVarianceProfiles.newBatchedVarianceProfile("code-356", "title-328");
        try {
            item.moveTo(BatchedVarianceProfileStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedVarianceProfileStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BatchedVarianceProfile item = BatchedVarianceProfiles.newBatchedVarianceProfile("code-356", "title-328");
        item.setStatus(BatchedVarianceProfileStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedVarianceProfileStatus.CREATED), "move");
    }
}
