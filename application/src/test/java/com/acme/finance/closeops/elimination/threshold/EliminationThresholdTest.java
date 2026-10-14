package com.acme.finance.closeops.elimination.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationThresholdTest {
    @Test
    void startsInDraft() {
        EliminationThreshold item = EliminationThresholds.newEliminationThreshold("code-841", "name-635");
        assertEquals(EliminationThresholdStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        EliminationThreshold item = EliminationThresholds.newEliminationThreshold("code-841", "name-635");
        try {
            item.moveTo(EliminationThresholdStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationThresholdStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        EliminationThreshold item = EliminationThresholds.newEliminationThreshold("code-841", "name-635");
        item.setStatus(EliminationThresholdStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationThresholdStatus.DRAFT), "move");
    }
}
