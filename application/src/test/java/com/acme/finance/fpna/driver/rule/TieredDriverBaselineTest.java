package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredDriverBaselineTest {
    @Test
    void startsInNew() {
        TieredDriverBaseline item = TieredDriverBaselines.newTieredDriverBaseline("code-830", "label-26");
        assertEquals(TieredDriverBaselineStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        TieredDriverBaseline item = TieredDriverBaselines.newTieredDriverBaseline("code-830", "label-26");
        try {
            item.moveTo(TieredDriverBaselineStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredDriverBaselineStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TieredDriverBaseline item = TieredDriverBaselines.newTieredDriverBaseline("code-830", "label-26");
        item.setStatus(TieredDriverBaselineStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredDriverBaselineStatus.NEW), "move");
    }
}
