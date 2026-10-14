package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingRollupTest {
    @Test
    void startsInOpen() {
        FilingRollup item = FilingRollups.newFilingRollup("code-408", "label-464");
        assertEquals(FilingRollupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        FilingRollup item = FilingRollups.newFilingRollup("code-408", "label-464");
        try {
            item.moveTo(FilingRollupStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingRollupStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FilingRollup item = FilingRollups.newFilingRollup("code-408", "label-464");
        item.setStatus(FilingRollupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingRollupStatus.OPEN), "move");
    }
}
