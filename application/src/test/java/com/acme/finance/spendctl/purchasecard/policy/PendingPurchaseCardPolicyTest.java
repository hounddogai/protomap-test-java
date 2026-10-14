package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPurchaseCardPolicyTest {
    @Test
    void startsInProposed() {
        PendingPurchaseCardPolicy item = PendingPurchaseCardPolicies.newPendingPurchaseCardPolicy("code-173", "label-473");
        assertEquals(PendingPurchaseCardPolicyStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        PendingPurchaseCardPolicy item = PendingPurchaseCardPolicies.newPendingPurchaseCardPolicy("code-173", "label-473");
        try {
            item.moveTo(PendingPurchaseCardPolicyStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingPurchaseCardPolicyStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingPurchaseCardPolicy item = PendingPurchaseCardPolicies.newPendingPurchaseCardPolicy("code-173", "label-473");
        item.setStatus(PendingPurchaseCardPolicyStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingPurchaseCardPolicyStatus.PROPOSED), "move");
    }
}
