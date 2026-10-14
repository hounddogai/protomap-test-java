package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPolicyBreachWindowTest {
    @Test
    void startsInIdle() {
        StrictPolicyBreachWindow item = StrictPolicyBreachWindows.newStrictPolicyBreachWindow("code-377", "name-519");
        assertEquals(StrictPolicyBreachWindowStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        StrictPolicyBreachWindow item = StrictPolicyBreachWindows.newStrictPolicyBreachWindow("code-377", "name-519");
        try {
            item.moveTo(StrictPolicyBreachWindowStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictPolicyBreachWindowStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StrictPolicyBreachWindow item = StrictPolicyBreachWindows.newStrictPolicyBreachWindow("code-377", "name-519");
        item.setStatus(StrictPolicyBreachWindowStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictPolicyBreachWindowStatus.IDLE), "move");
    }
}
