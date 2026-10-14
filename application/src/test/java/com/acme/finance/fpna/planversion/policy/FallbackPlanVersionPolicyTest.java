package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPlanVersionPolicyTest {
    @Test
    void startsInRequested() {
        FallbackPlanVersionPolicy item = FallbackPlanVersionPolicies.newFallbackPlanVersionPolicy("code-353", "label-337");
        assertEquals(FallbackPlanVersionPolicyStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        FallbackPlanVersionPolicy item = FallbackPlanVersionPolicies.newFallbackPlanVersionPolicy("code-353", "label-337");
        try {
            item.moveTo(FallbackPlanVersionPolicyStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackPlanVersionPolicyStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FallbackPlanVersionPolicy item = FallbackPlanVersionPolicies.newFallbackPlanVersionPolicy("code-353", "label-337");
        item.setStatus(FallbackPlanVersionPolicyStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackPlanVersionPolicyStatus.REQUESTED), "move");
    }
}
