package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptTierTest {
    @Test
    void startsInCreated() {
        ReceiptTier item = ReceiptTiers.newReceiptTier("code-419", "label-881");
        assertEquals(ReceiptTierStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ReceiptTier item = ReceiptTiers.newReceiptTier("code-419", "label-881");
        try {
            item.moveTo(ReceiptTierStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptTierStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ReceiptTier item = ReceiptTiers.newReceiptTier("code-419", "label-881");
        item.setStatus(ReceiptTierStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptTierStatus.CREATED), "move");
    }
}
