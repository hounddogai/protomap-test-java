package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachProfileTest {
    @Test
    void startsInPlanned() {
        PolicyBreachProfile item = PolicyBreachProfiles.newPolicyBreachProfile("code-156", "title-386");
        assertEquals(PolicyBreachProfileStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        PolicyBreachProfile item = PolicyBreachProfiles.newPolicyBreachProfile("code-156", "title-386");
        try {
            item.moveTo(PolicyBreachProfileStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachProfileStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PolicyBreachProfile item = PolicyBreachProfiles.newPolicyBreachProfile("code-156", "title-386");
        item.setStatus(PolicyBreachProfileStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachProfileStatus.PLANNED), "move");
    }
}
