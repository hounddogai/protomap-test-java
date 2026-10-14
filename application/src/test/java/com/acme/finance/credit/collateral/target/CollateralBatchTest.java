package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralBatchTest {
    @Test
    void startsInRequested() {
        CollateralBatch item = CollateralBatches.newCollateralBatch("code-386", "name-73");
        assertEquals(CollateralBatchStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        CollateralBatch item = CollateralBatches.newCollateralBatch("code-386", "name-73");
        try {
            item.moveTo(CollateralBatchStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralBatchStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CollateralBatch item = CollateralBatches.newCollateralBatch("code-386", "name-73");
        item.setStatus(CollateralBatchStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralBatchStatus.REQUESTED), "move");
    }
}
