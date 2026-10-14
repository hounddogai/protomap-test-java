package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTemplateAdjustmentTest {
    @Test
    void startsInDraft() {
        DefaultTemplateAdjustment item = DefaultTemplateAdjustments.newDefaultTemplateAdjustment("code-678", "name-941");
        assertEquals(DefaultTemplateAdjustmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        DefaultTemplateAdjustment item = DefaultTemplateAdjustments.newDefaultTemplateAdjustment("code-678", "name-941");
        try {
            item.moveTo(DefaultTemplateAdjustmentStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultTemplateAdjustmentStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DefaultTemplateAdjustment item = DefaultTemplateAdjustments.newDefaultTemplateAdjustment("code-678", "name-941");
        item.setStatus(DefaultTemplateAdjustmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultTemplateAdjustmentStatus.DRAFT), "move");
    }
}
