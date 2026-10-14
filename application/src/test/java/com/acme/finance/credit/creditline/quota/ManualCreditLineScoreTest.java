package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCreditLineScoreTest {
    @Test
    void startsInNew() {
        ManualCreditLineScore item = ManualCreditLineScores.newManualCreditLineScore("code-329", "label-500");
        assertEquals(ManualCreditLineScoreStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ManualCreditLineScore item = ManualCreditLineScores.newManualCreditLineScore("code-329", "label-500");
        try {
            item.moveTo(ManualCreditLineScoreStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualCreditLineScoreStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ManualCreditLineScore item = ManualCreditLineScores.newManualCreditLineScore("code-329", "label-500");
        item.setStatus(ManualCreditLineScoreStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualCreditLineScoreStatus.NEW), "move");
    }
}
