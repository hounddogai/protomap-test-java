package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyFilingThresholdTest {
    @Test
    void startsInNew() {
        LegacyFilingThreshold item = LegacyFilingThresholds.newLegacyFilingThreshold("code-667", "name-185");
        assertEquals(LegacyFilingThresholdStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        LegacyFilingThreshold item = LegacyFilingThresholds.newLegacyFilingThreshold("code-667", "name-185");
        try {
            item.moveTo(LegacyFilingThresholdStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyFilingThresholdStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LegacyFilingThreshold item = LegacyFilingThresholds.newLegacyFilingThreshold("code-667", "name-185");
        item.setStatus(LegacyFilingThresholdStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyFilingThresholdStatus.NEW), "move");
    }
}
