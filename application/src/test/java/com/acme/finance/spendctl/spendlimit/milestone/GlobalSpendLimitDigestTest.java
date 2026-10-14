package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitDigestTest {
    @Test
    void startsInProposed() {
        GlobalSpendLimitDigest item = GlobalSpendLimitDigests.newGlobalSpendLimitDigest("code-798", "title-660");
        assertEquals(GlobalSpendLimitDigestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        GlobalSpendLimitDigest item = GlobalSpendLimitDigests.newGlobalSpendLimitDigest("code-798", "title-660");
        try {
            item.moveTo(GlobalSpendLimitDigestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalSpendLimitDigestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalSpendLimitDigest item = GlobalSpendLimitDigests.newGlobalSpendLimitDigest("code-798", "title-660");
        item.setStatus(GlobalSpendLimitDigestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalSpendLimitDigestStatus.PROPOSED), "move");
    }
}
