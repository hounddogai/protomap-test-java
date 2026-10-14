package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCollateralBaselineTest {
    @Test
    void startsInDraft() {
        BatchedCollateralBaseline item = BatchedCollateralBaselines.newBatchedCollateralBaseline("code-522", "title-480");
        assertEquals(BatchedCollateralBaselineStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        BatchedCollateralBaseline item = BatchedCollateralBaselines.newBatchedCollateralBaseline("code-522", "title-480");
        try {
            item.moveTo(BatchedCollateralBaselineStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedCollateralBaselineStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BatchedCollateralBaseline item = BatchedCollateralBaselines.newBatchedCollateralBaseline("code-522", "title-480");
        item.setStatus(BatchedCollateralBaselineStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedCollateralBaselineStatus.DRAFT), "move");
    }
}
