package com.acme.finance.regreport.submission.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionTemplateTest {
    @Test
    void startsInDraft() {
        SubmissionTemplate item = SubmissionTemplates.newSubmissionTemplate("code-236", "title-568");
        assertEquals(SubmissionTemplateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        SubmissionTemplate item = SubmissionTemplates.newSubmissionTemplate("code-236", "title-568");
        try {
            item.moveTo(SubmissionTemplateStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionTemplateStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SubmissionTemplate item = SubmissionTemplates.newSubmissionTemplate("code-236", "title-568");
        item.setStatus(SubmissionTemplateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionTemplateStatus.DRAFT), "move");
    }
}
