package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPurchaseCardPolicyTest {
    @Test
    void startsInProposed() {
        FallbackPurchaseCardPolicy item = FallbackPurchaseCardPolicies.newFallbackPurchaseCardPolicy("code-853", "name-924");
        assertEquals(FallbackPurchaseCardPolicyStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        FallbackPurchaseCardPolicy item = FallbackPurchaseCardPolicies.newFallbackPurchaseCardPolicy("code-853", "name-924");
        try {
            item.moveTo(FallbackPurchaseCardPolicyStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackPurchaseCardPolicyStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackPurchaseCardPolicy item = FallbackPurchaseCardPolicies.newFallbackPurchaseCardPolicy("code-853", "name-924");
        item.setStatus(FallbackPurchaseCardPolicyStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackPurchaseCardPolicyStatus.PROPOSED), "move");
    }
}
