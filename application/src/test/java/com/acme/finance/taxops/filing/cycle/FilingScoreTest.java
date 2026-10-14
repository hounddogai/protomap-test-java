package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingScoreTest {
    @Test
    void startsInOpen() {
        FilingScore item = FilingScores.newFilingScore("code-442", "label-410");
        assertEquals(FilingScoreStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        FilingScore item = FilingScores.newFilingScore("code-442", "label-410");
        try {
            item.moveTo(FilingScoreStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingScoreStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FilingScore item = FilingScores.newFilingScore("code-442", "label-410");
        item.setStatus(FilingScoreStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingScoreStatus.OPEN), "move");
    }
}
