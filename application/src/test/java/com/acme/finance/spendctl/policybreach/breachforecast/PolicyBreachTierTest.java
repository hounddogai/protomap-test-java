package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachTierTest {
    @Test
    void startsInPlanned() {
        PolicyBreachTier item = PolicyBreachTiers.newPolicyBreachTier("code-722", "label-662");
        assertEquals(PolicyBreachTierStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        PolicyBreachTier item = PolicyBreachTiers.newPolicyBreachTier("code-722", "label-662");
        try {
            item.moveTo(PolicyBreachTierStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachTierStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PolicyBreachTier item = PolicyBreachTiers.newPolicyBreachTier("code-722", "label-662");
        item.setStatus(PolicyBreachTierStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachTierStatus.PLANNED), "move");
    }
}
