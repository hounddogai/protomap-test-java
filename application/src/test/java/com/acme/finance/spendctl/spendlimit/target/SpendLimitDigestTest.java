package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitDigestTest {
    @Test
    void startsInDraft() {
        SpendLimitDigest item = SpendLimitDigests.newSpendLimitDigest("code-718", "name-748");
        assertEquals(SpendLimitDigestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        SpendLimitDigest item = SpendLimitDigests.newSpendLimitDigest("code-718", "name-748");
        try {
            item.moveTo(SpendLimitDigestStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitDigestStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SpendLimitDigest item = SpendLimitDigests.newSpendLimitDigest("code-718", "name-748");
        item.setStatus(SpendLimitDigestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitDigestStatus.DRAFT), "move");
    }
}
