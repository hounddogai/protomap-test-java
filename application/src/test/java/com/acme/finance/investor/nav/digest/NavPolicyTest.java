package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavPolicyTest {
    @Test
    void startsInProposed() {
        NavPolicy item = NavPolicies.newNavPolicy("code-572", "name-321");
        assertEquals(NavPolicyStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        NavPolicy item = NavPolicies.newNavPolicy("code-572", "name-321");
        try {
            item.moveTo(NavPolicyStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavPolicyStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        NavPolicy item = NavPolicies.newNavPolicy("code-572", "name-321");
        item.setStatus(NavPolicyStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavPolicyStatus.PROPOSED), "move");
    }
}
