package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionWindowTest {
    @Test
    void startsInDraft() {
        DistributionWindow item = DistributionWindows.newDistributionWindow("code-718", "title-639");
        assertEquals(DistributionWindowStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        DistributionWindow item = DistributionWindows.newDistributionWindow("code-718", "title-639");
        try {
            item.moveTo(DistributionWindowStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionWindowStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DistributionWindow item = DistributionWindows.newDistributionWindow("code-718", "title-639");
        item.setStatus(DistributionWindowStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionWindowStatus.DRAFT), "move");
    }
}
