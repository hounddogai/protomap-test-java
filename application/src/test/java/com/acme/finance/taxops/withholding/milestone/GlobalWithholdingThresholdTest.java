package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalWithholdingThresholdTest {
    @Test
    void startsInNew() {
        GlobalWithholdingThreshold item = GlobalWithholdingThresholds.newGlobalWithholdingThreshold("code-992", "name-810");
        assertEquals(GlobalWithholdingThresholdStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        GlobalWithholdingThreshold item = GlobalWithholdingThresholds.newGlobalWithholdingThreshold("code-992", "name-810");
        try {
            item.moveTo(GlobalWithholdingThresholdStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalWithholdingThresholdStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        GlobalWithholdingThreshold item = GlobalWithholdingThresholds.newGlobalWithholdingThreshold("code-992", "name-810");
        item.setStatus(GlobalWithholdingThresholdStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalWithholdingThresholdStatus.NEW), "move");
    }
}
