package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredNavThresholdTest {
    @Test
    void startsInDraft() {
        TieredNavThreshold item = TieredNavThresholds.newTieredNavThreshold("code-61", "name-931");
        assertEquals(TieredNavThresholdStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        TieredNavThreshold item = TieredNavThresholds.newTieredNavThreshold("code-61", "name-931");
        try {
            item.moveTo(TieredNavThresholdStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredNavThresholdStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TieredNavThreshold item = TieredNavThresholds.newTieredNavThreshold("code-61", "name-931");
        item.setStatus(TieredNavThresholdStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredNavThresholdStatus.DRAFT), "move");
    }
}
