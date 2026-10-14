package com.acme.finance.credit.collateral.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralRecordTest {
    @Test
    void startsInOpen() {
        CollateralRecord item = CollateralRecords.newCollateralRecord("code-770", "label-104");
        assertEquals(CollateralRecordStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CollateralRecord item = CollateralRecords.newCollateralRecord("code-770", "label-104");
        try {
            item.moveTo(CollateralRecordStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralRecordStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CollateralRecord item = CollateralRecords.newCollateralRecord("code-770", "label-104");
        item.setStatus(CollateralRecordStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralRecordStatus.OPEN), "move");
    }
}
