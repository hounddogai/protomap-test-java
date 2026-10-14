package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptMappingTest {
    @Test
    void startsInCreated() {
        ReceiptMapping item = ReceiptMappings.newReceiptMapping("code-938", "label-491");
        assertEquals(ReceiptMappingStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ReceiptMapping item = ReceiptMappings.newReceiptMapping("code-938", "label-491");
        try {
            item.moveTo(ReceiptMappingStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptMappingStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ReceiptMapping item = ReceiptMappings.newReceiptMapping("code-938", "label-491");
        item.setStatus(ReceiptMappingStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptMappingStatus.CREATED), "move");
    }
}
