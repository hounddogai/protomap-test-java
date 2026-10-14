package com.acme.finance.spendctl.purchasecard.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPurchaseCardRecordTest {
    @Test
    void startsInOpen() {
        WeightedPurchaseCardRecord item = WeightedPurchaseCardRecords.newWeightedPurchaseCardRecord("code-501", "name-286");
        assertEquals(WeightedPurchaseCardRecordStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        WeightedPurchaseCardRecord item = WeightedPurchaseCardRecords.newWeightedPurchaseCardRecord("code-501", "name-286");
        try {
            item.moveTo(WeightedPurchaseCardRecordStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedPurchaseCardRecordStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        WeightedPurchaseCardRecord item = WeightedPurchaseCardRecords.newWeightedPurchaseCardRecord("code-501", "name-286");
        item.setStatus(WeightedPurchaseCardRecordStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedPurchaseCardRecordStatus.OPEN), "move");
    }
}
