package com.acme.finance.cashmgmt.pool.poolbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPoolPolicyTest {
    @Test
    void startsInProposed() {
        FallbackPoolPolicy item = FallbackPoolPolicies.newFallbackPoolPolicy("code-754", "title-60");
        assertEquals(FallbackPoolPolicyStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        FallbackPoolPolicy item = FallbackPoolPolicies.newFallbackPoolPolicy("code-754", "title-60");
        try {
            item.moveTo(FallbackPoolPolicyStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackPoolPolicyStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackPoolPolicy item = FallbackPoolPolicies.newFallbackPoolPolicy("code-754", "title-60");
        item.setStatus(FallbackPoolPolicyStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackPoolPolicyStatus.PROPOSED), "move");
    }
}
