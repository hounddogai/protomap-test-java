package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingScoreTest {
    @Test
    void startsInDraft() {
        WithholdingScore item = WithholdingScores.newWithholdingScore("code-925", "label-14");
        assertEquals(WithholdingScoreStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        WithholdingScore item = WithholdingScores.newWithholdingScore("code-925", "label-14");
        try {
            item.moveTo(WithholdingScoreStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingScoreStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WithholdingScore item = WithholdingScores.newWithholdingScore("code-925", "label-14");
        item.setStatus(WithholdingScoreStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingScoreStatus.DRAFT), "move");
    }
}
