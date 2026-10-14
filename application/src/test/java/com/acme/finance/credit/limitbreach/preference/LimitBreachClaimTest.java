package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachClaimTest {
    @Test
    void startsInDraft() {
        LimitBreachClaim item = LimitBreachClaims.newLimitBreachClaim("code-849", "name-256");
        assertEquals(LimitBreachClaimStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        LimitBreachClaim item = LimitBreachClaims.newLimitBreachClaim("code-849", "name-256");
        try {
            item.moveTo(LimitBreachClaimStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachClaimStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LimitBreachClaim item = LimitBreachClaims.newLimitBreachClaim("code-849", "name-256");
        item.setStatus(LimitBreachClaimStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachClaimStatus.DRAFT), "move");
    }
}
