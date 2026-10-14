package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryPolicyBreachOverrideTest {
    @Test
    void startsInIdle() {
        PrimaryPolicyBreachOverride item = PrimaryPolicyBreachOverrides.newPrimaryPolicyBreachOverride("code-716", "title-366");
        assertEquals(PrimaryPolicyBreachOverrideStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        PrimaryPolicyBreachOverride item = PrimaryPolicyBreachOverrides.newPrimaryPolicyBreachOverride("code-716", "title-366");
        try {
            item.moveTo(PrimaryPolicyBreachOverrideStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryPolicyBreachOverrideStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryPolicyBreachOverride item = PrimaryPolicyBreachOverrides.newPrimaryPolicyBreachOverride("code-716", "title-366");
        item.setStatus(PrimaryPolicyBreachOverrideStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryPolicyBreachOverrideStatus.IDLE), "move");
    }
}
