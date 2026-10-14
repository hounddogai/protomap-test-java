package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingTemplateTest {
    @Test
    void startsInDraft() {
        WithholdingTemplate item = WithholdingTemplates.newWithholdingTemplate("code-191", "name-966");
        assertEquals(WithholdingTemplateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        WithholdingTemplate item = WithholdingTemplates.newWithholdingTemplate("code-191", "name-966");
        try {
            item.moveTo(WithholdingTemplateStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingTemplateStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WithholdingTemplate item = WithholdingTemplates.newWithholdingTemplate("code-191", "name-966");
        item.setStatus(WithholdingTemplateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingTemplateStatus.DRAFT), "move");
    }
}
