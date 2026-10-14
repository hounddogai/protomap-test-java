package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredDriverWindowTest {
    @Test
    void startsInNew() {
        TieredDriverWindow item = TieredDriverWindows.newTieredDriverWindow("code-810", "name-157");
        assertEquals(TieredDriverWindowStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        TieredDriverWindow item = TieredDriverWindows.newTieredDriverWindow("code-810", "name-157");
        try {
            item.moveTo(TieredDriverWindowStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredDriverWindowStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TieredDriverWindow item = TieredDriverWindows.newTieredDriverWindow("code-810", "name-157");
        item.setStatus(TieredDriverWindowStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredDriverWindowStatus.NEW), "move");
    }
}
