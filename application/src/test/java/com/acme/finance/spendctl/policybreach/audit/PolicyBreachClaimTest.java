package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachClaimTest {
    @Test
    void startsInDraft() {
        PolicyBreachClaim item = PolicyBreachClaims.newPolicyBreachClaim("code-793", "title-781");
        assertEquals(PolicyBreachClaimStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PolicyBreachClaim item = PolicyBreachClaims.newPolicyBreachClaim("code-793", "title-781");
        try {
            item.moveTo(PolicyBreachClaimStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachClaimStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PolicyBreachClaim item = PolicyBreachClaims.newPolicyBreachClaim("code-793", "title-781");
        item.setStatus(PolicyBreachClaimStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachClaimStatus.DRAFT), "move");
    }
}
