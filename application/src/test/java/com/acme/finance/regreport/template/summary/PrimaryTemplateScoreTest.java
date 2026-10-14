package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryTemplateScoreTest {
    @Test
    void startsInPlanned() {
        PrimaryTemplateScore item = PrimaryTemplateScores.newPrimaryTemplateScore("code-112", "title-240");
        assertEquals(PrimaryTemplateScoreStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        PrimaryTemplateScore item = PrimaryTemplateScores.newPrimaryTemplateScore("code-112", "title-240");
        try {
            item.moveTo(PrimaryTemplateScoreStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryTemplateScoreStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PrimaryTemplateScore item = PrimaryTemplateScores.newPrimaryTemplateScore("code-112", "title-240");
        item.setStatus(PrimaryTemplateScoreStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryTemplateScoreStatus.PLANNED), "move");
    }
}
