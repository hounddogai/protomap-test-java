package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTemplateScoreTest {
    @Test
    void startsInNew() {
        StrictTemplateScore item = StrictTemplateScores.newStrictTemplateScore("code-62", "name-273");
        assertEquals(StrictTemplateScoreStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        StrictTemplateScore item = StrictTemplateScores.newStrictTemplateScore("code-62", "name-273");
        try {
            item.moveTo(StrictTemplateScoreStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictTemplateScoreStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictTemplateScore item = StrictTemplateScores.newStrictTemplateScore("code-62", "name-273");
        item.setStatus(StrictTemplateScoreStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictTemplateScoreStatus.NEW), "move");
    }
}
