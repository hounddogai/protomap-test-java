package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionPolicyTest {
    @Test
    void startsInNew() {
        PlanVersionPolicy item = PlanVersionPolicies.newPlanVersionPolicy("code-84", "name-152");
        assertEquals(PlanVersionPolicyStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        PlanVersionPolicy item = PlanVersionPolicies.newPlanVersionPolicy("code-84", "name-152");
        try {
            item.moveTo(PlanVersionPolicyStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionPolicyStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PlanVersionPolicy item = PlanVersionPolicies.newPlanVersionPolicy("code-84", "name-152");
        item.setStatus(PlanVersionPolicyStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionPolicyStatus.NEW), "move");
    }
}
