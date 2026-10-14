package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationThresholdTest {
    @Test
    void startsInNew() {
        ConsolidationThreshold item = ConsolidationThresholds.newConsolidationThreshold("code-860", "title-596");
        assertEquals(ConsolidationThresholdStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ConsolidationThreshold item = ConsolidationThresholds.newConsolidationThreshold("code-860", "title-596");
        try {
            item.moveTo(ConsolidationThresholdStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationThresholdStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ConsolidationThreshold item = ConsolidationThresholds.newConsolidationThreshold("code-860", "title-596");
        item.setStatus(ConsolidationThresholdStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationThresholdStatus.NEW), "move");
    }
}
