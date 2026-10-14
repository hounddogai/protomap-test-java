package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultReceiptTemplateTest {
    @Test
    void startsInRequested() {
        DefaultReceiptTemplate item = DefaultReceiptTemplates.newDefaultReceiptTemplate("code-817", "label-755");
        assertEquals(DefaultReceiptTemplateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        DefaultReceiptTemplate item = DefaultReceiptTemplates.newDefaultReceiptTemplate("code-817", "label-755");
        try {
            item.moveTo(DefaultReceiptTemplateStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultReceiptTemplateStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        DefaultReceiptTemplate item = DefaultReceiptTemplates.newDefaultReceiptTemplate("code-817", "label-755");
        item.setStatus(DefaultReceiptTemplateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultReceiptTemplateStatus.REQUESTED), "move");
    }
}
