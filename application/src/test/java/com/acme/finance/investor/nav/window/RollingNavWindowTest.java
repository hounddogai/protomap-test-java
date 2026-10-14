package com.acme.finance.investor.nav.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingNavWindowTest {
    @Test
    void startsInCreated() {
        RollingNavWindow item = RollingNavWindows.newRollingNavWindow("code-480", "title-569");
        assertEquals(RollingNavWindowStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RollingNavWindow item = RollingNavWindows.newRollingNavWindow("code-480", "title-569");
        try {
            item.moveTo(RollingNavWindowStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingNavWindowStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingNavWindow item = RollingNavWindows.newRollingNavWindow("code-480", "title-569");
        item.setStatus(RollingNavWindowStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingNavWindowStatus.CREATED), "move");
    }
}
