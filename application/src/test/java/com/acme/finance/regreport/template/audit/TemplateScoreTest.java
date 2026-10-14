package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateScoreTest {
    @Test
    void startsInNew() {
        TemplateScore item = TemplateScores.newTemplateScore("code-444", "title-727");
        assertEquals(TemplateScoreStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        TemplateScore item = TemplateScores.newTemplateScore("code-444", "title-727");
        try {
            item.moveTo(TemplateScoreStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateScoreStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TemplateScore item = TemplateScores.newTemplateScore("code-444", "title-727");
        item.setStatus(TemplateScoreStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateScoreStatus.NEW), "move");
    }
}
