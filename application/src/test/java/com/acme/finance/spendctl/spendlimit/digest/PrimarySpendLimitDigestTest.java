package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySpendLimitDigestTest {
    @Test
    void startsInProposed() {
        PrimarySpendLimitDigest item = PrimarySpendLimitDigests.newPrimarySpendLimitDigest("code-116", "name-972");
        assertEquals(PrimarySpendLimitDigestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PrimarySpendLimitDigest item = PrimarySpendLimitDigests.newPrimarySpendLimitDigest("code-116", "name-972");
        try {
            item.moveTo(PrimarySpendLimitDigestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimarySpendLimitDigestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PrimarySpendLimitDigest item = PrimarySpendLimitDigests.newPrimarySpendLimitDigest("code-116", "name-972");
        item.setStatus(PrimarySpendLimitDigestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimarySpendLimitDigestStatus.PROPOSED), "move");
    }
}
