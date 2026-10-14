package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedStatutoryReturnClaimTest {
    @Test
    void startsInCreated() {
        BatchedStatutoryReturnClaim item = BatchedStatutoryReturnClaims.newBatchedStatutoryReturnClaim("code-26", "label-564");
        assertEquals(BatchedStatutoryReturnClaimStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        BatchedStatutoryReturnClaim item = BatchedStatutoryReturnClaims.newBatchedStatutoryReturnClaim("code-26", "label-564");
        try {
            item.moveTo(BatchedStatutoryReturnClaimStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedStatutoryReturnClaimStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BatchedStatutoryReturnClaim item = BatchedStatutoryReturnClaims.newBatchedStatutoryReturnClaim("code-26", "label-564");
        item.setStatus(BatchedStatutoryReturnClaimStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedStatutoryReturnClaimStatus.CREATED), "move");
    }
}
