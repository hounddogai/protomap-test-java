package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRenewalPolicyTest {
    @Test
    void startsInProposed() {
        FallbackRenewalPolicy item = FallbackRenewalPolicies.newFallbackRenewalPolicy("code-526", "label-572");
        assertEquals(FallbackRenewalPolicyStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        FallbackRenewalPolicy item = FallbackRenewalPolicies.newFallbackRenewalPolicy("code-526", "label-572");
        try {
            item.moveTo(FallbackRenewalPolicyStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackRenewalPolicyStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackRenewalPolicy item = FallbackRenewalPolicies.newFallbackRenewalPolicy("code-526", "label-572");
        item.setStatus(FallbackRenewalPolicyStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackRenewalPolicyStatus.PROPOSED), "move");
    }
}
