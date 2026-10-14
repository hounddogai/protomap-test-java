package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateExceptionTest {
    @Test
    void startsInDraft() {
        TemplateException item = TemplateExceptions.newTemplateException("code-948", "title-24");
        assertEquals(TemplateExceptionStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        TemplateException item = TemplateExceptions.newTemplateException("code-948", "title-24");
        try {
            item.moveTo(TemplateExceptionStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateExceptionStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TemplateException item = TemplateExceptions.newTemplateException("code-948", "title-24");
        item.setStatus(TemplateExceptionStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateExceptionStatus.DRAFT), "move");
    }
}
