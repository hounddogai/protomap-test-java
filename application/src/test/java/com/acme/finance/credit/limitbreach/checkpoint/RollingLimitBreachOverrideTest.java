package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingLimitBreachOverrideTest {
    @Test
    void startsInPlanned() {
        RollingLimitBreachOverride item = RollingLimitBreachOverrides.newRollingLimitBreachOverride("code-348", "name-631");
        assertEquals(RollingLimitBreachOverrideStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        RollingLimitBreachOverride item = RollingLimitBreachOverrides.newRollingLimitBreachOverride("code-348", "name-631");
        try {
            item.moveTo(RollingLimitBreachOverrideStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingLimitBreachOverrideStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RollingLimitBreachOverride item = RollingLimitBreachOverrides.newRollingLimitBreachOverride("code-348", "name-631");
        item.setStatus(RollingLimitBreachOverrideStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingLimitBreachOverrideStatus.PLANNED), "move");
    }
}
