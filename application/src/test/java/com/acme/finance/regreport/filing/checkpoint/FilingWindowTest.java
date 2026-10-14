package com.acme.finance.regreport.filing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingWindowTest {
    @Test
    void startsInOpen() {
        FilingWindow item = FilingWindows.newFilingWindow("code-698", "name-620");
        assertEquals(FilingWindowStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        FilingWindow item = FilingWindows.newFilingWindow("code-698", "name-620");
        try {
            item.moveTo(FilingWindowStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingWindowStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FilingWindow item = FilingWindows.newFilingWindow("code-698", "name-620");
        item.setStatus(FilingWindowStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingWindowStatus.OPEN), "move");
    }
}
