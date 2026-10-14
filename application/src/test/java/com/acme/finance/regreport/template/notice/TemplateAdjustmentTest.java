package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateAdjustmentTest {
    @Test
    void startsInDraft() {
        TemplateAdjustment item = TemplateAdjustments.newTemplateAdjustment("code-126", "name-674");
        assertEquals(TemplateAdjustmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        TemplateAdjustment item = TemplateAdjustments.newTemplateAdjustment("code-126", "name-674");
        try {
            item.moveTo(TemplateAdjustmentStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateAdjustmentStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TemplateAdjustment item = TemplateAdjustments.newTemplateAdjustment("code-126", "name-674");
        item.setStatus(TemplateAdjustmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateAdjustmentStatus.DRAFT), "move");
    }
}
