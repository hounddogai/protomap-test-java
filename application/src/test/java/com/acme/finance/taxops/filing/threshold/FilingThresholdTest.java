package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingThresholdTest {
    @Test
    void startsInProposed() {
        FilingThreshold item = FilingThresholds.newFilingThreshold("code-620", "name-753");
        assertEquals(FilingThresholdStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        FilingThreshold item = FilingThresholds.newFilingThreshold("code-620", "name-753");
        try {
            item.moveTo(FilingThresholdStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingThresholdStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FilingThreshold item = FilingThresholds.newFilingThreshold("code-620", "name-753");
        item.setStatus(FilingThresholdStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingThresholdStatus.PROPOSED), "move");
    }
}
