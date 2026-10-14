package com.acme.finance.credit.limitbreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingLimitBreachDigestTest {
    @Test
    void startsInProposed() {
        PendingLimitBreachDigest item = PendingLimitBreachDigests.newPendingLimitBreachDigest("code-617", "label-978");
        assertEquals(PendingLimitBreachDigestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PendingLimitBreachDigest item = PendingLimitBreachDigests.newPendingLimitBreachDigest("code-617", "label-978");
        try {
            item.moveTo(PendingLimitBreachDigestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingLimitBreachDigestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingLimitBreachDigest item = PendingLimitBreachDigests.newPendingLimitBreachDigest("code-617", "label-978");
        item.setStatus(PendingLimitBreachDigestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingLimitBreachDigestStatus.PROPOSED), "move");
    }
}
