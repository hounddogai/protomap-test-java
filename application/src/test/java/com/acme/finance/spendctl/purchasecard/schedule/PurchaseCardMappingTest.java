package com.acme.finance.spendctl.purchasecard.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardMappingTest {
    @Test
    void startsInOpen() {
        PurchaseCardMapping item = PurchaseCardMappings.newPurchaseCardMapping("code-311", "label-303");
        assertEquals(PurchaseCardMappingStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PurchaseCardMapping item = PurchaseCardMappings.newPurchaseCardMapping("code-311", "label-303");
        try {
            item.moveTo(PurchaseCardMappingStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardMappingStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PurchaseCardMapping item = PurchaseCardMappings.newPurchaseCardMapping("code-311", "label-303");
        item.setStatus(PurchaseCardMappingStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardMappingStatus.OPEN), "move");
    }
}
