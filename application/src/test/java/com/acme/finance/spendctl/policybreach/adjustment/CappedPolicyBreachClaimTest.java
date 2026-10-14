package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachClaimTest {
    @Test
    void startsInNew() {
        CappedPolicyBreachClaim item = CappedPolicyBreachClaims.newCappedPolicyBreachClaim("code-29", "title-487");
        assertEquals(CappedPolicyBreachClaimStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        CappedPolicyBreachClaim item = CappedPolicyBreachClaims.newCappedPolicyBreachClaim("code-29", "title-487");
        try {
            item.moveTo(CappedPolicyBreachClaimStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedPolicyBreachClaimStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CappedPolicyBreachClaim item = CappedPolicyBreachClaims.newCappedPolicyBreachClaim("code-29", "title-487");
        item.setStatus(CappedPolicyBreachClaimStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedPolicyBreachClaimStatus.NEW), "move");
    }
}
