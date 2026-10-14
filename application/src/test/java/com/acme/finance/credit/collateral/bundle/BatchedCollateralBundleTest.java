package com.acme.finance.credit.collateral.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCollateralBundleTest {
    @Test
    void startsInOpen() {
        BatchedCollateralBundle item = BatchedCollateralBundles.newBatchedCollateralBundle("code-561", "name-318");
        assertEquals(BatchedCollateralBundleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        BatchedCollateralBundle item = BatchedCollateralBundles.newBatchedCollateralBundle("code-561", "name-318");
        try {
            item.moveTo(BatchedCollateralBundleStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedCollateralBundleStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        BatchedCollateralBundle item = BatchedCollateralBundles.newBatchedCollateralBundle("code-561", "name-318");
        item.setStatus(BatchedCollateralBundleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedCollateralBundleStatus.OPEN), "move");
    }
}
