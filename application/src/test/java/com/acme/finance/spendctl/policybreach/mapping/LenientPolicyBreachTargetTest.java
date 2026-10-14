package com.acme.finance.spendctl.policybreach.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPolicyBreachTargetTest {
    @Test
    void startsInIdle() {
        LenientPolicyBreachTarget item = LenientPolicyBreachTargets.newLenientPolicyBreachTarget("code-447", "name-140");
        assertEquals(LenientPolicyBreachTargetStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        LenientPolicyBreachTarget item = LenientPolicyBreachTargets.newLenientPolicyBreachTarget("code-447", "name-140");
        try {
            item.moveTo(LenientPolicyBreachTargetStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientPolicyBreachTargetStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LenientPolicyBreachTarget item = LenientPolicyBreachTargets.newLenientPolicyBreachTarget("code-447", "name-140");
        item.setStatus(LenientPolicyBreachTargetStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientPolicyBreachTargetStatus.IDLE), "move");
    }
}
