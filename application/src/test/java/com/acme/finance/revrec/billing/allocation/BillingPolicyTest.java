package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingPolicyTest {
    @Test
    void startsInRequested() {
        BillingPolicy item = BillingPolicies.newBillingPolicy("code-662", "label-288");
        assertEquals(BillingPolicyStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        BillingPolicy item = BillingPolicies.newBillingPolicy("code-662", "label-288");
        try {
            item.moveTo(BillingPolicyStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingPolicyStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BillingPolicy item = BillingPolicies.newBillingPolicy("code-662", "label-288");
        item.setStatus(BillingPolicyStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingPolicyStatus.REQUESTED), "move");
    }
}
