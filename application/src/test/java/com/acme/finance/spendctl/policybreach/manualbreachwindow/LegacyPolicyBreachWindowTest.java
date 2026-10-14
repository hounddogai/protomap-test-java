package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachWindowTest {
    @Test
    void startsInNew() {
        LegacyPolicyBreachWindow item = LegacyPolicyBreachWindows.newLegacyPolicyBreachWindow("code-536", "name-374");
        assertEquals(LegacyPolicyBreachWindowStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        LegacyPolicyBreachWindow item = LegacyPolicyBreachWindows.newLegacyPolicyBreachWindow("code-536", "name-374");
        try {
            item.moveTo(LegacyPolicyBreachWindowStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyPolicyBreachWindowStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LegacyPolicyBreachWindow item = LegacyPolicyBreachWindows.newLegacyPolicyBreachWindow("code-536", "name-374");
        item.setStatus(LegacyPolicyBreachWindowStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyPolicyBreachWindowStatus.NEW), "move");
    }
}
