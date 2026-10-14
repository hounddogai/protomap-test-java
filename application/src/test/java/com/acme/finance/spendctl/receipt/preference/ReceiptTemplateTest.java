package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptTemplateTest {
    @Test
    void startsInRequested() {
        ReceiptTemplate item = ReceiptTemplates.newReceiptTemplate("code-171", "label-434");
        assertEquals(ReceiptTemplateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ReceiptTemplate item = ReceiptTemplates.newReceiptTemplate("code-171", "label-434");
        try {
            item.moveTo(ReceiptTemplateStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptTemplateStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReceiptTemplate item = ReceiptTemplates.newReceiptTemplate("code-171", "label-434");
        item.setStatus(ReceiptTemplateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptTemplateStatus.REQUESTED), "move");
    }
}
