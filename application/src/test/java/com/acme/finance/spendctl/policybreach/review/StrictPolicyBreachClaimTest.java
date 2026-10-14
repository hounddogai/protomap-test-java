package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPolicyBreachClaimTest {
    @Test
    void startsInDraft() {
        StrictPolicyBreachClaim item = StrictPolicyBreachClaims.newStrictPolicyBreachClaim("code-258", "label-500");
        assertEquals(StrictPolicyBreachClaimStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        StrictPolicyBreachClaim item = StrictPolicyBreachClaims.newStrictPolicyBreachClaim("code-258", "label-500");
        try {
            item.moveTo(StrictPolicyBreachClaimStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictPolicyBreachClaimStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StrictPolicyBreachClaim item = StrictPolicyBreachClaims.newStrictPolicyBreachClaim("code-258", "label-500");
        item.setStatus(StrictPolicyBreachClaimStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictPolicyBreachClaimStatus.DRAFT), "move");
    }
}
