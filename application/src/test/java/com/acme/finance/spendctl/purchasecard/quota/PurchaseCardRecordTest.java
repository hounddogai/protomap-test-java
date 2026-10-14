package com.acme.finance.spendctl.purchasecard.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardRecordTest {
    @Test
    void startsInOpen() {
        PurchaseCardRecord item = PurchaseCardRecords.newPurchaseCardRecord("code-384", "label-520");
        assertEquals(PurchaseCardRecordStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        PurchaseCardRecord item = PurchaseCardRecords.newPurchaseCardRecord("code-384", "label-520");
        try {
            item.moveTo(PurchaseCardRecordStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardRecordStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PurchaseCardRecord item = PurchaseCardRecords.newPurchaseCardRecord("code-384", "label-520");
        item.setStatus(PurchaseCardRecordStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardRecordStatus.OPEN), "move");
    }
}
